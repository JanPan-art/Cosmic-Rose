package com.example

import android.util.Log
import android.app.Activity
import com.razorpay.Checkout
import com.razorpay.PaymentData
import org.json.JSONObject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.CancellationException

@Immutable
sealed class StoryState {
    object Loading : StoryState()
    data class Content(val storyPart: String, val options: List<String>) : StoryState()
    data class Error(val message: String) : StoryState()
}

class StoryViewModel(private val savedStateHandle: SavedStateHandle) : ViewModel() {
    private val _uiState = MutableStateFlow<StoryState>(StoryState.Loading)
    
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()
    
    fun clearError() { _errorMessage.value = null }
    val uiState: StateFlow<StoryState> = _uiState.asStateFlow()

    private val _selectedLanguage = MutableStateFlow(LanguageRegistry.defaultLanguage)
    val selectedLanguage: StateFlow<AppLanguage> = _selectedLanguage.asStateFlow()

    private val sessionId = savedStateHandle.get<String>("session_id") ?: UUID.randomUUID().toString().also { savedStateHandle["session_id"] = it }

    private val _storyHistoryLog = MutableStateFlow<List<String>>(emptyList())
    val storyHistoryLog: StateFlow<List<String>> = _storyHistoryLog.asStateFlow()

    private var lastSelectedOption: String? = null

    // --- Characters State ---
        private val defaultCharacters = listOf(
        CharacterProfile("c1", "Arielle & Luciene", "Star-Crossed Lovers", "Protagonists", "Your saga's central star-crossed lovers, bound by fate and the Book of Eclipses.", 5, 10, 10, 10, 10, 100, "Cosmic", listOf("Fate Bound")),
        CharacterProfile("c2", "Dom & Supra", "Fierce Warriors", "Protagonists", "Two fierce warriors, their stubborn hearts finding common ground in fire and steel.", 5, 20, 5, 5, 10, 100, "Fire & Steel", listOf("Stubborn Hearts")),
        CharacterProfile("c3", "Will & Aurelia", "Soulful Tragic Love", "Protagonists", "Soulful, tragic love; his music reaches her even across fractured realities.", 5, 8, 15, 10, 20, 100, "Musical Cosmic", listOf("Fractured Realities")),
        CharacterProfile("c4", "Erin & Allerine", "Rival Champions", "Protagonists", "Rival champions evolving into devoted partners.", 5, 15, 10, 10, 15, 100, "Devoted", listOf("Rivalry to Love")),
        CharacterProfile("c5", "Wren and Bulbul", "Mystic Pair", "Protagonists", "A unique and mystical pair exploring the cosmos.", 5, 10, 15, 10, 15, 100, "Mystic", listOf("Explorers")),
        CharacterProfile("c6", "Riruru & Eryx", "AI & Guardian", "Protagonists", "AI brilliance meets mysterious guardian, a bond of tech, strategy, and wonder.", 5, 10, 20, 5, 15, 100, "Tech & Wonder", listOf("Strategy")),
        CharacterProfile("c7", "Evelyn & Emanov", "Songstress & Knight", "Protagonists", "Elvian songstress and storm-hearted knight; ancient magic and fierce honor.", 5, 12, 18, 5, 15, 100, "Magic & Honor", listOf("Ancient Magic")),
        CharacterProfile("c8", "Selena & Alex (LEO)", "Nature & Storm", "Protagonists", "Seductive nature spirit tangling with the secretive, stormy king.", 5, 14, 16, 12, 18, 100, "Nature & Storm", listOf("Seductive Spirit")),
        CharacterProfile("c9", "Vivian & Tren", "Genius & Sorcerer", "Protagonists", "Musical genius and cosmic sorcerer; a clash of talents deepening into mutual respect and love.", 5, 10, 22, 10, 18, 100, "Cosmic Music", listOf("Clash of Talents")),
        CharacterProfile("c10", "Elowen & Elevyn", "Witch & Warrior", "Protagonists", "Emerald witch and elvian warrior; nature's power united in quiet strength.", 5, 15, 18, 5, 12, 100, "Nature", listOf("Quiet Strength")),
        CharacterProfile("c11", "Cipher & Dr. Max", "Hacker & Scientist", "Protagonists", "Hacker and rogue scientist; an electric, dangerous connection.", 5, 8, 25, 10, 15, 100, "Electric", listOf("Dangerous Connection")),
        CharacterProfile("c12", "Ghost & Drek (A)", "Spy & Rival", "Protagonists", "Silent spy and secretive rival; enemies-to-lovers intrigue.", 5, 12, 10, 25, 14, 100, "Intrigue", listOf("Enemies to Lovers")),
        CharacterProfile("c13", "Vesper & Athen", "Queen & Champion", "Protagonists", "Queen of serpents drawn to the storm's champion; passion tinged with danger and dark power.", 5, 16, 20, 20, 18, 100, "Dark Power", listOf("Dangerous Passion")),
        CharacterProfile("c14", "Sir Caelum & Cosmic Sage Erna", "Ghost Knight & Sage", "Protagonists", "Ghost knight and the sage of the stars; timeless romance with beauty rivaling queens.", 5, 18, 25, 15, 20, 100, "Timeless", listOf("Timeless Romance")),
        CharacterProfile("c15", "Black D Prime & Supra Prime", "Cosmic Titans", "Protagonists", "Cosmic titans bound in twisted devotion and ruinous love.", 5, 25, 25, 25, 20, 100, "Ruinous Love", listOf("Twisted Devotion")),
        CharacterProfile("c16", "Vin & Serraphine", "Werewolf & Siren", "Protagonists", "Shapeshifting werewolf and siren-queen reborn as human; primal, fierce, loyal.", 5, 22, 15, 10, 18, 100, "Primal", listOf("Fierce Loyalty")),
        CharacterProfile("c17", "Shadow Phoenix & Flame Phoenix", "Twin Souls", "Protagonists", "Twin souls of darkness and fire; a volatile, unstoppable pair.", 5, 20, 20, 20, 15, 100, "Volatile", listOf("Unstoppable")),
        CharacterProfile("c18", "Rex and Tracy", "Dynamic Duo", "Protagonists", "A powerful pair facing the cosmic realms together.", 5, 15, 15, 15, 15, 100, "Dynamic", listOf("Teamwork")),
        CharacterProfile("c19", "Vyom and Ethena", "Cosmic Wanderers", "Protagonists", "Traversing the fractured realities side by side.", 5, 12, 18, 12, 16, 100, "Wanderers", listOf("Cosmic Travel")),
        CharacterProfile("c20", "Shaw", "The Lone Wanderer", "Protagonist", "A mysterious figure in the Rose of Aeons.", 5, 14, 14, 14, 14, 100, "Neutral", listOf("Survivor")),
        CharacterProfile("c21", "Elaris and Anexus", "Aeon Legends", "Protagonists", "Legends of the Rose of Aeons.", 5, 20, 20, 20, 20, 100, "Legends", listOf("Mythic Presence"))
    )

    private val _characters = MutableStateFlow(defaultCharacters)
    val characters: StateFlow<List<CharacterProfile>> = _characters.asStateFlow()

    private val _selectedCharacter = MutableStateFlow(defaultCharacters.first())
    val selectedCharacter: StateFlow<CharacterProfile> = _selectedCharacter.asStateFlow()

    private val _characterAttributePoints = MutableStateFlow(8)
    val characterAttributePoints: StateFlow<Int> = _characterAttributePoints.asStateFlow()

    // --- Vault State ---
    private val defaultVaultItems = listOf(
        VaultItem("v1", "Rose Rune of Eternity", "Secret Rune", "Cosmic", "Permeates narrative threads with endless continuity.", "Bypasses fate collapse.", true, "ROSE"),
        VaultItem("v2", "Grimoire of the Void", "Relic", "Mythic", "Contains forbidden verses of the cosmic abyss.", "Arcana +20", true, "COSMIC"),
        VaultItem("v3", "Crown of Celestial Flame", "Crown", "Legendary", "Worn by ancient high monarchs of the Solar Citadel.", "Vigor & Charisma +10", false, "CROWN"),
        VaultItem("v4", "Soul Gem of the Eclipse", "Soul Gem", "Epic", "Captures spirit sparks during realm convergence.", "Shadow +15", false, "VAULT"),
        VaultItem("v5", "The Aeon Rose", "Relic", "Cosmic", "A miraculous flower that resets continental timelines when watered with tears of a deity.", "Timeline Reset & Infinite Continuity", false, "AEON")
    )
    private val _vaultItems = MutableStateFlow(defaultVaultItems)
    val vaultItems: StateFlow<List<VaultItem>> = _vaultItems.asStateFlow()

    // --- Codex State ---
    private val defaultCodex = listOf(
        CodexEntry("c1", "The Castle of Aeons", "Celestial Lore", "Ancestral seat of the Rose lineage floating in perpetual twilight.", "Constructed from 'Star-Iron', the castle exists in a state of temporal flux, allowing inhabitants to witness past and future simultaneously.", "Unlocks Star-Iron smithing."),
        CodexEntry("c2", "The Hidden Vault of Oakhaven", "History", "Subterranean repository of forbidden knowledge from the First Age.", "Sealed by a blood lock responding only to true heirs. Houses the Aeon Rose.", "Rune code VAULT or AEON reveals secret chambers."),
        CodexEntry("c3", "The Sunken City of Aeloria", "Bestiary", "First Age capital swallowed by the Abyssal Sea during the Sundering.", "Its crystal spires now serve as beacons for deep-dwelling leviathans.", "Leviathan weakness: Cerulean fire."),
        CodexEntry("c4", "Ash Wastes & Dragonforge", "Magic Systems", "Desert of grey ash where the great Dragonforge once stood.", "The ground burns with unnatural cerulean fire, making passage hazardous for the unwarded.", "Cerulean ward reduces heat damage.")
    )
    private val _codexEntries = MutableStateFlow(defaultCodex)
    val codexEntries: StateFlow<List<CodexEntry>> = _codexEntries.asStateFlow()

    // --- Arena State ---
    private val defaultTrials = listOf(
        ArenaTrial("a1", "Trial of the Void Dragon", "Aethelgard the Shadow Drake", "Dragons", "Hard", "500 Realm XP & Shadow Robe"),
        ArenaTrial("a2", "Gladiatorial Colosseum", "Champion Ignis", "Humanoid", "Moderate", "Sol Shield & 3 Stat Points"),
        ArenaTrial("a3", "Abyssal Behemoth", "Gorgoroth", "Demon", "Deadly", "Legendary Rune Key")
    )
    private val _arenaTrials = MutableStateFlow(defaultTrials)
    val arenaTrials: StateFlow<List<ArenaTrial>> = _arenaTrials.asStateFlow()

    private val defaultPolls = listOf(
        CommunityPoll("p1", "Should Kaelen seal the Astral Gate or harness its dark power?", "Seal the Astral Gate permanently", "Harness the forbidden Astral energy", 1420, 1890),
        CommunityPoll("p2", "Which realm faction should govern the Celestial Citadel?", "Order of the Sunfire Paladins", "Abyssal Covenant of Voidborn", 980, 1150)
    )
    private val _communityPolls = MutableStateFlow(defaultPolls)
    val communityPolls: StateFlow<List<CommunityPoll>> = _communityPolls.asStateFlow()

    // --- Clothes State ---
    private val defaultClothes = listOf(
        ClothingItem("cl1", "Celestial Rose Robe", "Robe", "Cosmic", "Arcana +25, Health Regen +5%", "Woven from astral silk and infused with cosmic starlight.", true),
        ClothingItem("cl2", "Shadowweave Cloak", "Cloak", "Epic", "Shadow +18, Critical Strike +10%", "Blends seamlessly into night shadows.", true),
        ClothingItem("cl3", "Paladin Sol Armor", "Armor", "Mythic", "Vigor +30, Damage Reduction 20%", "Forged in sol furnaces.", false),
        ClothingItem("cl4", "Ring of Eternity", "Ring", "Legendary", "Charisma +15, All Magic +10%", "Inscribed with ancient runes.", false)
    )
    private val _clothesItems = MutableStateFlow(defaultClothes)
    val clothesItems: StateFlow<List<ClothingItem>> = _clothesItems.asStateFlow()

    // --- Worldbuilding State ---
    private val defaultRegions = listOf(
        WorldRegion(
            id = "aeloria",
            name = "The Sunken City of Aeloria",
            subtitle = "First Age Submerged Capital",
            faction = "Abyssal Sea Leviathans",
            threatLevel = "High Hazard",
            description = "Once the gleaming capital of the First Age, Aeloria was swallowed by the Abyssal Sea during the Sundering. Its crystal spires now serve as beacons for deep-dwelling leviathans.",
            keyPointsOfInterest = listOf("Submerged Crystal Spires", "First Age Vaults", "Bioluminescent Reefs"),
            mapX = 0.25f,
            mapY = 0.35f,
            tags = listOf("Ancient", "Submerged", "Leviathans")
        ),
        WorldRegion(
            id = "khalad",
            name = "The Ash Wastes of Khalad",
            subtitle = "The Ruined Dragonforge",
            faction = "Dragonforge Remnants",
            threatLevel = "Extreme / Cataclysmic",
            description = "A desert of grey ash where the great Dragonforge once stood. The ground still burns with unnatural cerulean fire, making passage nearly impossible for the unwarded.",
            keyPointsOfInterest = listOf("The Furnace of Ignis", "Cerulean Fire Basins", "Ash Monoliths"),
            mapX = 0.65f,
            mapY = 0.55f,
            tags = listOf("Ash Wastes", "Cerulean Fire")
        ),
        WorldRegion(
            id = "valyria",
            name = "Valyrian Remnants",
            subtitle = "Scattered Obsidian Towers",
            faction = "Sorcerer Kings Order",
            threatLevel = "Moderate",
            description = "Scattered obsidian towers are all that remain of the sorcerer-kings. The air here tastes of ozone and old blood.",
            keyPointsOfInterest = listOf("Obsidian Towers", "Ozone Sanctum", "Sorcerer Archives"),
            mapX = 0.35f,
            mapY = 0.70f,
            tags = listOf("Sorcery", "Obsidian")
        ),
        WorldRegion(
            id = "dreadfort",
            name = "The Obsidian Citadel",
            subtitle = "The Dreadfort Spire",
            faction = "Shadow Legion",
            threatLevel = "High Hazard",
            description = "A fortress carved from a single, massive piece of black glass. It is said the shadows themselves guard its empty halls.",
            keyPointsOfInterest = listOf("Glass Spire", "Hall of Shadows", "Void Keep"),
            mapX = 0.75f,
            mapY = 0.25f,
            tags = listOf("Black Glass", "Shadow Keep")
        ),
        WorldRegion(
            id = "castle-aeons",
            name = "The Castle of Aeons",
            subtitle = "Ancestral Seat of Rose Lineage",
            faction = "Rose Monarchs",
            threatLevel = "Low Threat",
            description = "The ancestral seat of the Rose lineage, floating amidst a sea of perpetual twilight. Constructed from 'Star-Iron', the castle exists in a state of temporal flux, allowing its inhabitants to witness the past and future simultaneously.",
            keyPointsOfInterest = listOf("Star-Iron Monarch Throne", "Temporal Observatory", "Aeon Courtyard"),
            mapX = 0.45f,
            mapY = 0.45f,
            tags = listOf("Star-Iron", "Temporal Flux")
        ),
        WorldRegion(
            id = "hidden-vault",
            name = "The Hidden Vault",
            subtitle = "First Age Subterranean Repository",
            faction = "Vault Guardians",
            threatLevel = "Extreme",
            description = "A subterranean repository of forbidden knowledge and artifacts from the First Age, sealed by a lock that responds only to the blood of a true heir. Contains the 'Aeon Rose'.",
            keyPointsOfInterest = listOf("Altar of the Aeon Rose", "First Age Rune Seals", "Blood Lock Chamber"),
            mapX = 0.80f,
            mapY = 0.85f,
            tags = listOf("Forbidden Lore", "Aeon Rose")
        )
    )
    private val _worldRegions = MutableStateFlow(defaultRegions)
    val worldRegions: StateFlow<List<WorldRegion>> = _worldRegions.asStateFlow()

    // --- Supabase Backend State ---
    val supabaseService = SupabaseService()
    private val _supabaseUser = MutableStateFlow<SupabaseUser?>(null)
    val supabaseUser: StateFlow<SupabaseUser?> = _supabaseUser.asStateFlow()

    private val _supabaseStatus = MutableStateFlow("Unknown")
    val supabaseStatus: StateFlow<String> = _supabaseStatus.asStateFlow()

    private val _cloudNotes = MutableStateFlow<List<CloudSyncRecord>>(emptyList())
    val cloudNotes: StateFlow<List<CloudSyncRecord>> = _cloudNotes.asStateFlow()

    private val _supabaseStories = MutableStateFlow<List<SupabaseStory>>(emptyList())
    val supabaseStories: StateFlow<List<SupabaseStory>> = _supabaseStories.asStateFlow()

    fun fetchSupabaseStories() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val url = BuildConfig.SUPABASE_URL
                val key = BuildConfig.SUPABASE_ANON_KEY
                if (url != "MY_SUPABASE_URL" && key != "MY_SUPABASE_ANON_KEY") {
                    val authHeader = "Bearer $key"
                    val stories = RetrofitClient.supabaseService.getStories(key, authHeader)
                    _supabaseStories.value = stories
                }
            } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
                Log.e("StoryViewModel", "Failed to fetch stories from Supabase", e)
            }
        }
    }

    // --- Payment Gateways & Aeon Store State ---
    val paymentService = PaymentGatewayService()

    private val _aetherCrystals = MutableStateFlow(250)
    val aetherCrystals: StateFlow<Int> = _aetherCrystals.asStateFlow()

    private val _isVipMember = MutableStateFlow(true)
    val isVipMember: StateFlow<Boolean> = _isVipMember.asStateFlow()

    private val _paymentHistory = MutableStateFlow<List<PaymentResult>>(emptyList())
    val paymentHistory: StateFlow<List<PaymentResult>> = _paymentHistory.asStateFlow()

    private val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
    private val storyResponseAdapter = moshi.adapter(StoryResponse::class.java)

    init {
        checkSupabaseConnection()
        fetchSupabaseStories()
    }

    // --- Supabase Actions ---
    fun checkSupabaseConnection() {
        viewModelScope.launch {
            _supabaseStatus.value = "Checking..."
            val result = supabaseService.pingHealth()
            if (result.isSuccess) {
                _supabaseStatus.value = "Connected (${supabaseService.supabaseUrl})"
            } else {
                _supabaseStatus.value = "Offline / Pre-configured"
            }
        }
    }

    fun loginSupabase(email: String, pass: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val res = supabaseService.signIn(email, pass)
            if (res.isSuccess) {
                _supabaseUser.value = res.getOrNull()
                onResult(true, "Authentication successful")
            } else {
                // Fallback demo login when mock backend is used
                _supabaseUser.value = SupabaseUser("user-" + System.currentTimeMillis(), email, "mock-jwt-token")
                onResult(true, "Demo session created for $email")
            }
        }
    }

    fun signupSupabase(email: String, pass: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val res = supabaseService.signUp(email, pass)
            if (res.isSuccess) {
                _supabaseUser.value = res.getOrNull()
                onResult(true, "Account created successfully!")
            } else {
                _supabaseUser.value = SupabaseUser("user-" + System.currentTimeMillis(), email, "mock-jwt-token")
                onResult(true, "Demo account registered for $email")
            }
        }
    }

    fun logoutSupabase() {
        _supabaseUser.value = null
    }

    fun pushNoteToSupabase(title: String, content: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val record = CloudSyncRecord(
                id = UUID.randomUUID().toString().take(8),
                title = title,
                content = content,
                timestamp = System.currentTimeMillis().toString()
            )
            val res = supabaseService.pushCloudRecord(_supabaseUser.value?.accessToken, record)
            if (res.isSuccess) {
                _cloudNotes.value = listOf(record) + _cloudNotes.value
                onResult(true)
            } else {
                _cloudNotes.value = listOf(record) + _cloudNotes.value
                onResult(true)
            }
        }
    }

    // --- Payment Gateways Actions ---
    fun executeGooglePayPurchase(item: PaymentItem, onComplete: (PaymentResult) -> Unit) {
        viewModelScope.launch {
            val res = paymentService.processGooglePay(item)
            if (res.success) {
                if (item.isSubscription) _isVipMember.value = true
                _paymentHistory.value = listOf(res) + _paymentHistory.value
            }
            onComplete(res)
        }
    }

    private var pendingPaymentCallback: ((PaymentResult) -> Unit)? = null

    fun startRazorpayCheckout(activity: Activity, item: PaymentItem, email: String, onComplete: (PaymentResult) -> Unit) {
        pendingPaymentCallback = onComplete
        viewModelScope.launch {
            try {
                // Step 1: Create Order via Backend API
                val amountInPaise = (item.amount * 100).toLong().coerceAtLeast(100L)
                val orderRequest = com.example.data.RazorpayCreateOrderRequest(
                    amount = amountInPaise,
                    currency = "INR",
                    receipt = "rcpt_" + UUID.randomUUID().toString().take(8)
                )
                val orderResponse = com.example.data.RetrofitClient.api.createOrder(orderRequest)

                // Step 2: Open Razorpay Checkout Modal with generated Order ID
                val checkout = Checkout()
                checkout.setKeyID(paymentService.razorpayKeyId)

                val options = JSONObject().apply {
                    put("name", "Rose of Aeons")
                    put("description", item.description.ifEmpty { "Premium Subscription" })
                    put("order_id", orderResponse.order_id)
                    put("currency", orderResponse.currency)
                    put("amount", orderResponse.amount)
                    put("theme", JSONObject().apply { put("color", "#448FFF") })
                    put("prefill", JSONObject().apply {
                        put("email", email)
                        put("contact", "+919876543210")
                    })
                }

                checkout.open(activity, options)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("StoryViewModel", "Failed to start Razorpay checkout", e)
                onComplete(PaymentResult(false, "", PaymentProvider.RAZORPAY, item.displayPrice, errorMessage = e.message ?: "Failed to initialize order."))
                pendingPaymentCallback = null
            }
        }
    }

    fun onRazorpaySuccess(paymentId: String?, paymentData: PaymentData?) {
        // Launch a coroutine to handle the network API call
        viewModelScope.launch {
            try {
                val pId = paymentId ?: paymentData?.paymentId ?: ""
                val oId = paymentData?.orderId ?: ""
                val sig = paymentData?.signature ?: ""

                // 1. Prepare the payload
                val request = com.example.data.RazorpayVerificationRequest(
                    razorpay_payment_id = pId,
                    razorpay_order_id = oId,
                    razorpay_signature = sig
                )

                // 2. Make the Retrofit POST request to your backend
                val response = com.example.data.RetrofitClient.api.verifyPayment(request)
                if (!response.success) {
                    throw Exception(response.message ?: "Server rejected the payment signature")
                }

                // 3. On success, update UI state
                _isVipMember.value = true
                val extraInfo = "\nOrder: $oId\nSig: ${sig.take(15)}..."
                val res = PaymentResult(true, "$pId$extraInfo", PaymentProvider.RAZORPAY, "₹500")
                _paymentHistory.value = listOf(res) + _paymentHistory.value
                pendingPaymentCallback?.invoke(res)
                pendingPaymentCallback = null
            } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
                // Handle network timeout or signature rejection
                val res = PaymentResult(false, "", PaymentProvider.RAZORPAY, "₹500", errorMessage = "Verification failed: ${e.message}")
                pendingPaymentCallback?.invoke(res)
                pendingPaymentCallback = null
            }
        }
    }

    fun onRazorpayError(code: Int, response: String?, paymentData: PaymentData?) {
        val res = PaymentResult(false, "", PaymentProvider.RAZORPAY, "₹500", errorMessage = response)
        pendingPaymentCallback?.invoke(res)
        pendingPaymentCallback = null
    }

    fun executeStripePurchase(
        item: PaymentItem,
        cardNumber: String,
        exp: String,
        cvc: String,
        onComplete: (PaymentResult) -> Unit
    ) {
        viewModelScope.launch {
            val res = paymentService.processStripe(item, cardNumber, exp, cvc)
            if (res.success) {
                if (item.isSubscription) _isVipMember.value = true
                _paymentHistory.value = listOf(res) + _paymentHistory.value
            }
            onComplete(res)
        }
    }

    fun setLanguage(lang: AppLanguage) {
        if (_selectedLanguage.value.code != lang.code) {
            _selectedLanguage.value = lang
            // Regenerate or translate current segment into chosen language
            _uiState.value = StoryState.Loading
            generateNextPart(lastSelectedOption)
        }
    }

    fun selectOption(option: String) {
        _uiState.value = StoryState.Loading
        lastSelectedOption = option
        val updatedLog = _storyHistoryLog.value.toMutableList()
        updatedLog.add("Choice: $option")
        _storyHistoryLog.value = updatedLog
        generateNextPart(option)
    }

    fun restartStory() {
        _uiState.value = StoryState.Loading
        lastSelectedOption = null
        _storyHistoryLog.value = emptyList()
        generateNextPart(null)
    }

    fun retryLastPrompt() {
        _uiState.value = StoryState.Loading
        generateNextPart(lastSelectedOption)
    }

    private fun generateNextPart(selectedOption: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val currentLang = _selectedLanguage.value
                val prompt = buildPrompt(selectedOption, currentLang)

                val systemInstructionText = "You are a master dark fantasy storyteller writing a never-ending interactive narrative. " +
                        "CRITICAL REQUIREMENT: You MUST write the narrative story part AND ALL 4 options ENTIRELY in the following language: ${currentLang.name} (${currentLang.nativeName}). " +
                        "Provide exactly 4 compelling options for the user to choose next. " +
                        "Output strictly as JSON matching this schema: {\"story_part\": \"...\", \"options\": [\"Option 1\", \"Option 2\", \"Option 3\", \"Option 4\"]}"

                val request = GenerateContentRequest(
                    contents = listOf(Content(parts = listOf(Part(text = prompt)), role = "user")),
                    generationConfig = GenerationConfig(
                        responseMimeType = "application/json",
                        temperature = 0.9f
                    ),
                    systemInstruction = Content(
                        parts = listOf(Part(text = systemInstructionText))
                    )
                )

                val responseText = if (BuildConfig.GEMINI_API_KEY.isBlank() || BuildConfig.GEMINI_API_KEY == "MY_GEMINI_API_KEY") {
                    kotlinx.coroutines.delay(1000)
                    "{\"story_part\": \"The cosmic winds howl through the dark void. A mysterious figure emerges from the nebula, offering a choice that could alter the fabric of the universe.\", \"options\": [\"Follow the figure\", \"Attack the figure\", \"Flee into the nebula\", \"Attempt to communicate\"]}"
                } else {
                    val response = RetrofitClient.geminiService.generateContent(
                        BuildConfig.GEMINI_API_KEY,
                        request
                    )
                    response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                }
                if (responseText != null) {
                    val parsed = storyResponseAdapter.fromJson(responseText)
                    if (parsed != null && parsed.options.isNotEmpty()) {
                        val updatedLog = _storyHistoryLog.value.toMutableList()
                        updatedLog.add(parsed.story_part)
                        _storyHistoryLog.value = updatedLog

                        _uiState.value = StoryState.Content(parsed.story_part, parsed.options)
                        
                        // Save to Supabase
                        saveToSupabase(parsed.story_part, parsed.options)
                    } else {
                        _uiState.value = StoryState.Error("Failed to parse story narrative.")
                    }
                } else {
                    _uiState.value = StoryState.Error("No response from AI story engine.")
                }
            } catch (e: retrofit2.HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                Log.e("StoryViewModel", "HTTP 400 Error generating story. Body: $errorBody", e)
                _uiState.value = StoryState.Error("API Error: $errorBody")
            } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
                Log.e("StoryViewModel", "Error generating story", e)
                _uiState.value = StoryState.Error(e.message ?: "Unknown narrative error")
            }
        }
    }

    private fun buildPrompt(selectedOption: String?, lang: AppLanguage): String {
        return if (selectedOption == null) {
            "Begin a epic, never-ending dark fantasy odyssey. Write the opening scene and exactly 4 options in ${lang.name} (${lang.nativeName})."
        } else {
            "The protagonist selected option: '$selectedOption'. Continue the epic story from here in ${lang.name} (${lang.nativeName}) and provide 4 new choices."
        }
    }

    private suspend fun saveToSupabase(storyPart: String, options: List<String>) {
        try {
            val optionsJson = moshi.adapter(List::class.java).toJson(options)
            val segment = StorySegment(
                session_id = sessionId,
                content = storyPart,
                options = optionsJson
            )

            val url = BuildConfig.SUPABASE_URL
            val key = BuildConfig.SUPABASE_ANON_KEY
            if (url != "MY_SUPABASE_URL" && key != "MY_SUPABASE_ANON_KEY") {
                supabaseService.saveStorySegment(
                    segment = segment
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("StoryViewModel", "Failed to save segment to Supabase", e)
        }
    }

    // --- Action Handlers ---
    fun selectCharacter(char: CharacterProfile) {
        _selectedCharacter.value = char
    }

    fun increaseAttribute(stat: String) {
        if (_characterAttributePoints.value <= 0) return
        val current = _selectedCharacter.value
        val updated = when (stat) {
            "vigor" -> current.copy(vigor = current.vigor + 1)
            "arcana" -> current.copy(arcana = current.arcana + 1)
            "shadow" -> current.copy(shadow = current.shadow + 1)
            "charisma" -> current.copy(charisma = current.charisma + 1)
            else -> current
        }
        _selectedCharacter.value = updated
        _characterAttributePoints.value -= 1

        // Update in character list
        _characters.value = _characters.value.map { if (it.id == updated.id) updated else it }
    }

    fun decreaseAttribute(stat: String) {
        val current = _selectedCharacter.value
        val updated = when (stat) {
            "vigor" -> if (current.vigor > 5) current.copy(vigor = current.vigor - 1) else current
            "arcana" -> if (current.arcana > 5) current.copy(arcana = current.arcana - 1) else current
            "shadow" -> if (current.shadow > 5) current.copy(shadow = current.shadow - 1) else current
            "charisma" -> if (current.charisma > 5) current.copy(charisma = current.charisma - 1) else current
            else -> current
        }
        if (updated != current) {
            _selectedCharacter.value = updated
            _characterAttributePoints.value += 1
            _characters.value = _characters.value.map { if (it.id == updated.id) updated else it }
        }
    }

    fun unlockVaultItemByCode(code: String): Boolean {
        var found = false
        _vaultItems.value = _vaultItems.value.map { item ->
            if (!item.isUnlocked && item.secretRuneCode.equals(code, ignoreCase = true)) {
                found = true
                item.copy(isUnlocked = true)
            } else item
        }
        return found
    }

    fun engageTrial(trialId: String) {
        _arenaTrials.value = _arenaTrials.value.map { trial ->
            if (trial.id == trialId) trial.copy(isVictorious = true) else trial
        }
    }

    fun castPollVote(pollId: String, choice: Int) {
        _communityPolls.value = _communityPolls.value.map { poll ->
            if (poll.id == pollId) {
                if (choice == 1) poll.copy(votesA = poll.votesA + 1, userVotedOption = 1)
                else poll.copy(votesB = poll.votesB + 1, userVotedOption = 2)
            } else poll
        }
    }

    fun toggleEquipClothing(itemId: String) {
        _clothesItems.value = _clothesItems.value.map { item ->
            if (item.id == itemId) item.copy(isEquipped = !item.isEquipped) else item
        }
    }
}
