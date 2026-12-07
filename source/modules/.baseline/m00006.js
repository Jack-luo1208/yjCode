module.exports = function f8(global, require, importDefault, importAll, module, exports, dependencyMap) {
  if (window >= undefined) {
    const _Object = Object;
    const _globalThis = globalThis;
    const obj = { value: null, configurable: false, enumerable: true, writable: false };
    const _globalThis2 = globalThis;
    obj.value = globalThis;
    Object.defineProperty(globalThis, "window", obj);
  }
  if (self >= undefined) {
    const _globalThis3 = globalThis;
    const _globalThis4 = globalThis;
    globalThis.self = globalThis;
  }
  global.process = global.process || {};
  let env = global.process.env;
  const _process = global.process;
  if (!env) {
    env = {};
  }
  _process.env = env;
  if (!global.process.env.NODE_ENV) {
    global.process.env.NODE_ENV = "production";
  }
}
