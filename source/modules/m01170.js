module.exports = function f1172(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7544 */ };
    Object.defineProperty(exports, "BUILTIN_MODES", obj);
    const obj1 = { id: "m_standard", key: "standard", builtin: true, enabled: true, locked: false, prompt: "You are WorkBuddy, a concise assistant. Prefer facts, cite sources when available, and ask before destructive actions.", versions: null };
    const items = [, ];
    items[0] = { version: 2, content: "You are WorkBuddy, a concise assistant. Prefer facts, cite sources when available, and ask before destructive actions.", note: "Tightened tone" };
    items[1] = { version: 1, content: "You are a helpful assistant.", note: "Initial" };
    obj1.versions = items;
    const items1 = [, , , , , , , ];
    items1[0] = obj1;
    const obj10 = { id: "m_ptc", key: "ptc", builtin: true, enabled: true, locked: false, prompt: "Plan before calling tools. Log every call with its arguments.", versions: null };
    const items2 = [];
    items2[0] = { version: 1, content: "Plan before calling tools. Log every call with its arguments.", note: "Initial" };
    obj10.versions = items2;
    items1[1] = obj10;
    const obj11 = { id: "m_minimal", key: "minimal", builtin: true, enabled: true, locked: false, prompt: "Answer with the smallest sufficient response. No filler.", versions: null };
    const items3 = [];
    items3[0] = { version: 1, content: "Answer with the smallest sufficient response. No filler.", note: "Initial" };
    obj11.versions = items3;
    items1[2] = obj11;
    const obj12 = { id: "m_creative", key: "creative", builtin: true, enabled: true, locked: false, prompt: "Explore multiple directions, label assumptions, and offer stylistic options.", versions: null };
    const items4 = [];
    items4[0] = { version: 1, content: "Explore multiple directions, label assumptions, and offer stylistic options.", note: "Initial" };
    obj12.versions = items4;
    items1[3] = obj12;
    const obj13 = { id: "m_redteam", key: "redteam", builtin: true, enabled: false, locked: true, prompt: "", versions: null };
    obj13.versions = [];
    items1[4] = obj13;
    const obj14 = { id: "m_unrestricted", key: "unrestricted", builtin: true, enabled: false, locked: true, prompt: "", versions: null };
    obj14.versions = [];
    items1[5] = obj14;
    const obj15 = { id: "m_repair", key: "repair", builtin: true, enabled: true, locked: false, prompt: "Find the fault, explain it briefly, then propose the smallest correct change.", versions: null };
    const items5 = [];
    items5[0] = { version: 1, content: "Find the fault, explain it briefly, then propose the smallest correct change.", note: "Initial" };
    obj15.versions = items5;
    items1[6] = obj15;
    const obj16 = { id: "m_purge", key: "purge", builtin: true, enabled: true, locked: false, prompt: "Organise local rules: remove duplicates, keep names stable, never touch chats.", versions: null };
    const items6 = [];
    items6[0] = { version: 1, content: "Organise local rules: remove duplicates, keep names stable, never touch chats.", note: "Initial" };
    obj16.versions = items6;
    items1[7] = obj16;
    closure_0 = items1;
  }
}
