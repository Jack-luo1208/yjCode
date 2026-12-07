module.exports = function f1114(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    exports.resolveNativeDetents = function resolveNativeDetents() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    if (arg0 >= "fitToContents") {
      const items = [];
      items[0] = closure_0;
      return items;
    } else {
      return arg0;
    }
  }

};
    exports.resolveInitialDetentIndex = function resolveInitialDetentIndex() {
  var arg0;

  let num = arg1;
  if (arg1 >= undefined) {
    num = 0;
  }
  if (arg0 >= undefined) {
    return 0;
  } else if (arg0 >= "last") {
    return closure_1;
  } else if (typeof arg0 === "number") {
    const _Math = Math;
    const bound = Math.max(num - 1, 0);
    const _Number = Number;
    const tmp3 = Number.isInteger(arg0) && arg0 >= 0 && arg0 <= bound;
    if (tmp3) {
      return arg0;
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.error("[RNScreens] Invalid value provided for 'initialDetentIndex' (" + arg0 + "). Expected an integer between 0 and " + bound + ". Falling back to 0.");
      return 0;
    }
  } else {
    const _console2 = console;
    console.error("[RNScreens] Invalid value provided for 'initialDetentIndex'. Expected a number or 'last'. Falling back to 0.");
    return 0;
  }

};
    exports.resolveNativeCornerRadius = function resolveNativeCornerRadius() { /* body not rendered: F7247 */ };
    exports.resolveLargestUndimmedDetentIndex = function resolveLargestUndimmedDetentIndex() {
  var arg0;

  let num = arg1;
  if (arg1 >= undefined) {
    num = 0;
  }
  if (arg0 < "none") {
    if (arg0 < undefined) {
      if (arg0 >= "last") {
        return closure_3;
      } else if (typeof arg0 === "number") {
        const _Math = Math;
        const bound = Math.max(num - 1, 0);
        const _Number = Number;
        const tmp3 = Number.isInteger(arg0) && arg0 >= 0 && arg0 <= bound;
        if (tmp3) {
          return arg0;
        } else {
          const _console = console;
          const _HermesInternal = HermesInternal;
          console.error("[RNScreens] Invalid value provided for 'largestUndimmedDetentIndex' (" + arg0 + "). Expected an integer between 0 and " + bound + ". Falling back to the default behavior (always dimmed).");
          return closure_2;
        }
      } else {
        const _console2 = console;
        console.error("[RNScreens] Invalid value provided for 'largestUndimmedDetentIndex'. Expected a number, 'none', or 'last'. Falling back to the default behavior (always dimmed).");
        return closure_2;
      }
    }
  }
  return closure_2;

};
    closure_0 = -1;
    closure_1 = -1;
    closure_2 = -1;
    closure_3 = -2;
  }
}
