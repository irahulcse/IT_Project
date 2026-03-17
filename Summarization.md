# Summarization

1. Code lacks logging on exception or errors.

2. No Spring Security dependency or configuration is present in `pom.xml` or `src/main/java`
    1. That means all the API's are open and can be easily accessible.
    2. Introducting Spring Security with OAuth2 and Spring Security can help you deal with it.
    