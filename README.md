# YouTube MCP Server

A Spring Boot [Model Context Protocol (MCP)](https://modelcontextprotocol.io/) server that lets AI agents and
assistants search YouTube. It exposes one MCP tool, `search_youtube`, backed by the
[SerpAPI YouTube engine](https://serpapi.com/youtube-search-api).

It is used by the TravelAgent in [ai-agents](https://github.com/n-kishore1983/ai-agents) to suggest destination
videos, alongside [travel-planner-mcp](https://github.com/n-kishore1983/travel-planner-mcp).

## Design

```mermaid
flowchart LR
    Client[MCP client<br/>e.g. VS Code agent] -->|MCP over SSE| Server[youtube-mcp]
    Server --> Tool[SearchTools<br/>search_youtube]
    Tool -->|HTTPS| SerpAPI[SerpAPI YouTube engine]
```

1. An MCP client connects to the server over SSE and lists its tools.
2. The client's model calls `search_youtube` with a search query.
3. `SearchTools` calls SerpAPI and returns the video results.

## Tool: `search_youtube`

| Parameter | Description |
|---|---|
| `searchQuery` | Text to search for on YouTube, e.g. `things to do in Kyoto` |

Returns `video_results`, each with:

| Field | Description |
|---|---|
| `position_on_page` | Rank in the results |
| `title` | Video title |
| `link` | Video URL |
| `description` | Video description |
| `thumbnail.static` | Thumbnail image URL |

## Tech stack

- Java 21, Spring Boot 4.1
- Spring AI 2.0 MCP server (`spring-ai-starter-mcp-server-webmvc`, synchronous, SSE transport)
- SerpAPI YouTube engine

## Requirements

- Java 21
- A SerpAPI key
- An OpenAI API key (required by the OpenAI starter on the classpath)

## Configuration

| Environment variable | Purpose |
|---|---|
| `GOOGLE_SERP_API_KEY` | SerpAPI YouTube search |
| `OPENAI_API_KEY` | OpenAI starter configuration |

Other settings live in `src/main/resources/application.yaml`.

## Run

```bash
export GOOGLE_SERP_API_KEY=your_serpapi_key
export OPENAI_API_KEY=your_openai_key

./mvnw spring-boot:run
```

The server listens on port `8082`. The SSE endpoint is `http://localhost:8082/sse`.

## Use from VS Code

Add the server to `.vscode/mcp.json`:

```json
{
  "servers": {
    "youtube-mcp-server": {
      "url": "http://localhost:8082/sse",
      "type": "http"
    }
  }
}
```

You can also test it with the [MCP Inspector](https://github.com/modelcontextprotocol/inspector):

```bash
npx @modelcontextprotocol/inspector
```

Then connect to `http://localhost:8082/sse` with the SSE transport.

## Project structure

```text
src/main/java/com/learning/
├── YoutubeMcpApplication.java     # entry point
├── domain/
│   └── VideoSearchResponse.java   # SerpAPI response records
└── tools/
    └── SearchTools.java           # search_youtube MCP tool
```
