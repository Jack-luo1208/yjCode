module.exports = function f213(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = require(22);
  closure_2 = { log: "log", info: "info", warn: "warn", error: "error", fatal: "error" };
  closure_3 = null;
  const obj1 = { logIfNoNativeHook() {
  var arg0;

  const applyResult = HermesBuiltin.apply(1);
  if (typeof closure_0.nativeLoggingHook === "undefined") {
    const logToConsole = closure_4.logToConsole;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    HermesBuiltin.applyWithNewTarget(items, closure_4);
  } else {
    const tmp17 = closure_3;
    if (tmp17) {
      if (arg0 >= "warn") {
        const items1 = [];
        HermesBuiltin.applyArguments(applyResult, 0);
        HermesBuiltin.applyWithNewTarget(items1, undefined);
      }
    }
  }

}, logToConsole() {
  var arg0;

  try {
  } catch (e) {
    const applyResult = HermesBuiltin.apply(1);
    const tmp5 = closure_2[arg0];
    const _Object = Object;
    const text = `Level "${arg0}`;
    const str2 = Object.keys(closure_2);
    closure_1(tmp5, `Level "${arg0}` + "\" not one of " + str2.toString());
    const _console = console;
    const items = [];
    const tmp10 = console[tmp5];
    HermesBuiltin.applyArguments(applyResult, 0);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }

}, setWarningHandler() {
  var arg0;

  closure_3 = arg0;

} };
  closure_4 = obj1;
  closure_5 = obj1;
}
