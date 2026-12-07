module.exports = function f800(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "RNSLog", obj);
  closure_0 = require(766);
  closure_1 = { log() {
  var arg0;

  const applyResult = HermesBuiltin.apply(1);
  if (closure_0.featureFlags.stable.debugLogging) {
    const _console = console;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }

}, warn() {
  var arg0;

  const applyResult = HermesBuiltin.apply(1);
  if (closure_0.featureFlags.stable.debugLogging) {
    const _console = console;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }

}, error() {
  var arg0;

  const applyResult = HermesBuiltin.apply(1);
  if (closure_0.featureFlags.stable.debugLogging) {
    const _console = console;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }

}, info() {
  var arg0;

  const applyResult = HermesBuiltin.apply(1);
  if (closure_0.featureFlags.stable.debugLogging) {
    const _console = console;
    const items = [];
    items[0] = arg0;
    HermesBuiltin.applyArguments(applyResult, 1);
    const _console2 = console;
    HermesBuiltin.applyWithNewTarget(items, console);
  }

} };
}
