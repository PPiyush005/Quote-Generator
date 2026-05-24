# 💬 Quote Generator Backend

A Spring Boot REST API that generates AI-powered quotes by category using the **Groq API** (LLaMA 3.1 model).

---

## 🚀 Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Groq API** (LLaMA 3.1 8B Instant)
- **Maven**

---

## 📁 Project Structure

```
src/main/java/com/QuoteGenerator/QuoteGenerator_Backend/
├── controller/
│   └── QuoteController.java       # REST endpoint
├── service/
│   └── quoteService.java          # Groq API integration
├── model/
│   └── QuoteResponse.java         # Response DTO
├── config/
│   └── AppConfig.java             # Beans configuration
└── QuoteGeneratorBackendApplication.java
```

---

## ⚙️ Setup & Installation

### 1. Clone the repository
```bash
git clone https://github.com/your-username/QuoteGenerator-Backend.git
cd QuoteGenerator-Backend
```

### 2. Get a Groq API Key
- Go to [console.groq.com](https://console.groq.com)
- Sign up for free (no credit card needed)
- Navigate to **API Keys** → **Create API Key**
- Copy the key starting with `gsk_...`

### 3. Configure `application.properties`
```properties
groq.api.key=YOUR_GROQ_API_KEY_HERE
groq.api.url=https://api.groq.com/openai/v1/chat/completions
groq.model=llama-3.1-8b-instant
```

> ⚠️ **Never push your API key to GitHub!** Add `application.properties` to `.gitignore`

### 4. Run the application
```bash
mvn spring-boot:run
```

Server starts at `http://localhost:8080`

---

## 📡 API Endpoints

### Get a Quote
```
GET /api/quote?category={category}
```

| Parameter  | Type   | Required | Default      | Description          |
|------------|--------|----------|--------------|----------------------|
| `category` | String | No       | motivational | Quote category/topic |

### Example Request
```bash
GET http://localhost:8080/api/quote?category=wisdom
```

### Example Response
```json
{
  "text": "The only true wisdom is in knowing you know nothing.",
  "author": "Socrates",
  "category": "wisdom"
}
```

### Supported Categories
| Category     |
|--------------|
| motivational |
| wisdom       |
| philosophical|
| science      |
| humor        |
| leadership   |
| creativity   |

> You can pass **any category** — the AI will generate a relevant quote!

---

## 🔒 Environment Variables (for Production)

Instead of hardcoding in `application.properties`, use environment variables:

```properties
groq.api.key=${GROQ_API_KEY}
```

Then set the environment variable:
```bash
export GROQ_API_KEY=gsk_xxxxxxxxxxxxxxxx
```

---

## 🛡️ .gitignore

Make sure your `.gitignore` includes:
```
application.properties
*.env
```

---

## 🌱 What I Learned

- Building REST APIs with Spring Boot
- Calling external APIs using `RestTemplate`
- Parsing JSON responses with `ObjectMapper`
- Using `@Value` for configuration injection
- Layered architecture: Controller → Service → Model

---

## 📌 Future Improvements

- [ ] Add frontend (React / HTML)
- [ ] Save favourite quotes to a database
- [ ] Add more categories
- [ ] Add caching to reduce API calls
- [ ] Deploy to Railway / Render

---

## 👨‍💻 Author

Piyush Parashar  
Learning Spring Boot | Java Developer in Progress 🚀

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
