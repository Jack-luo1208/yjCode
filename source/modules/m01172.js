module.exports = function f1174(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let normalizeBaseUrl;
  try {
    normalizeBaseUrl = function normalizeBaseUrl() { /* body not rendered: F7548 */ };
  } catch (e) {
    closure_16 = normalizeBaseUrl;
    closure_17 = function readModelIds() { /* body not rendered: F7549 */ };
    closure_18 = function probeProvider() { /* body not rendered: F7550 */ };
    closure_19 = function ProvidersScreen() { /* body not rendered: F7551 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7552 */ };
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
    closure_1 = require(300);
    closure_2 = require(599);
    closure_3 = require(1119);
    closure_4 = require(1141);
    closure_5 = require(1161);
    closure_6 = require(1163);
    closure_7 = require(1159);
    closure_8 = require(1166);
    closure_9 = require(1156);
    closure_10 = require(1155);
    closure_11 = require(1157);
    closure_12 = require(1158);
    closure_13 = require(1121);
    closure_14 = require(227);
    const items = [, , , , , ];
    items[0] = { id: "openai", label: "OpenAI", baseUrl: "https://api.openai.com/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[1] = { id: "deepseek", label: "DeepSeek", baseUrl: "https://api.deepseek.com/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[2] = { id: "moonshot", label: "Moonshot", baseUrl: "https://api.moonshot.cn/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[3] = { id: "openrouter", label: "OpenRouter", baseUrl: "https://openrouter.ai/api/v1", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    items[4] = { id: "ollama", label: "Ollama", baseUrl: "http://127.0.0.1:11434", modelsPath: "/api/tags", chatPath: "/api/chat", requiresKey: false, apiStyle: "ollama" };
    items[5] = { id: "custom", label: "", baseUrl: "", modelsPath: "/models", chatPath: "/chat/completions", requiresKey: true, apiStyle: "openai" };
    closure_15 = items;
  }
}
