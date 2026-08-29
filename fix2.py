import re

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'r') as f:
    content = f.read()

# 1. Remove LaunchedEffect block
content = re.sub(r'    val snackbarHostState = remember \{ SnackbarHostState\(\) \}\n    LaunchedEffect\(errorMessage\) \{.*?\n    \}\n', '', content, flags=re.DOTALL)

# 2. Remove Box wrapper
content = content.replace('    Box(modifier = Modifier.fillMaxSize()) {\n    Column(', '    Column(')

# 3. Remove SnackbarHost at the end
# The end looks like:
#    }
#        SnackbarHost(
#            hostState = snackbarHostState,
#            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 16.dp)
#        )
#    }
#}
content = re.sub(r'\s*SnackbarHost\(\s*hostState = snackbarHostState,\s*modifier = Modifier.align\(Alignment.BottomCenter\).padding\(bottom = 16.dp\)\s*\)', '', content, flags=re.DOTALL)

# 4. We probably have too many or too few braces at the end. Let's just fix the end of the file.
# The original file ended exactly with:
#                                 }
#                             }
#                         }
#                     }
#                 }
#             }
#         }
#     }
# }
# Let's strip all trailing whitespace and braces and add exactly what we need.
# Wait, let's just use regex to clean the end.

with open('/app/applet/app/src/main/java/com/example/ui/screens/StoryScreen.kt', 'w') as f:
    f.write(content)
