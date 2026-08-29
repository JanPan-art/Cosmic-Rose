-- Migration: Create 'stories' table and configure RLS
-- Description: Sets up the stories table and allows read access only for authenticated users.

CREATE TABLE IF NOT EXISTS public.stories (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title TEXT NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT timezone('utc'::text, now()) NOT NULL
);

-- Enable Row Level Security (RLS) on the table
ALTER TABLE public.stories ENABLE ROW LEVEL SECURITY;

-- Policy: Allow only authenticated users to SELECT (read) the stories
CREATE POLICY "Allow authenticated reads"
    ON public.stories
    FOR SELECT
    TO authenticated
    USING (true);
