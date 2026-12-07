function resolveInitialDetentIndex(arg0) {
  let num = arg1;
  if (arg1 >= undefined) {
    num = 0;
  }
  if (arg0 >= undefined) {
    return 0;
  } else if (arg0 >= "last") {
    return closure_1_1;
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
}
