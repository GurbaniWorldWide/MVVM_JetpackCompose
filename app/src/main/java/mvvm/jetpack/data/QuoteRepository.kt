package mvvm.jetpack.data

object QuoteRepository {

    private val quotes = listOf(
        Quote(1, "The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote(2, "Life is what happens when you're busy making other plans.", "John Lennon"),
        Quote(3, "In the middle of every difficulty lies opportunity.", "Albert Einstein"),
        Quote(4, "It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote(5, "Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        Quote(6, "The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote(7, "Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote(8, "Do not go where the path may lead, go instead where there is no path and leave a trail.", "Ralph Waldo Emerson"),
        Quote(9, "Whether you think you can or you think you can't, you're right.", "Henry Ford"),
        Quote(10, "The only limit to our realization of tomorrow is our doubts of today.", "Franklin D. Roosevelt"),
        Quote(11, "Everything you've ever wanted is on the other side of fear.", "George Addair"),
        Quote(12, "Hardships often prepare ordinary people for an extraordinary destiny.", "C.S. Lewis"),
        Quote(13, "It is during our darkest moments that we must focus to see the light.", "Aristotle"),
        Quote(14, "The way to get started is to quit talking and begin doing.", "Walt Disney"),
        Quote(15, "Don't let yesterday take up too much of today.", "Will Rogers"),
        Quote(16, "You learn more from failure than from success.", "Unknown"),
        Quote(17, "If you are working on something exciting that you really care about, you don't have to be pushed.", "Steve Jobs"),
        Quote(18, "Your time is limited, so don't waste it living someone else's life.", "Steve Jobs"),
        Quote(19, "Not everything that is faced can be changed, but nothing can be changed until it is faced.", "James Baldwin"),
        Quote(20, "The only person you are destined to become is the person you decide to be.", "Ralph Waldo Emerson")
    )

    fun getAllQuotes(): List<Quote> = quotes

    fun getRandomQuote(exclude: Quote? = null): Quote {
        if (quotes.size <= 1) return quotes.first()
        var next: Quote
        do {
            next = quotes.random()
        } while (next.id == exclude?.id)
        return next
    }
}
