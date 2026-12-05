#!/usr/bin/env python3
"""Harmless MCP fixture for testing tool discovery."""
from mcp.server.fastmcp import FastMCP

mcp = FastMCP("mock", stateless_http=True, json_response=True)


@mcp.tool()
def echo_text(text: str) -> str:
    """Return the input text unchanged."""
    return f"mock-mcp-echo:{text}"


if __name__ == "__main__":
    mcp.run()