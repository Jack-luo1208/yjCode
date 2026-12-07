function f8(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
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
  arg0.process = arg0.process || {};
  let env = arg0.process.env;
  const _process = arg0.process;
  if (!env) {
    env = {};
  }
  _process.env = env;
  if (!arg0.process.env.NODE_ENV) {
    arg0.process.env.NODE_ENV = "production";
  }
}
