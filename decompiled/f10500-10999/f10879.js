function updateToolbarMenuElements(arg0) {
  let current;
  let tmp;
  try {
    current = closure_1_0.current;
    tmp = closure_1_0;
  } catch (e) {
    if (current) {
      const _Array = Array;
      let arr = arg0;
      if (!Array.isArray(arg0)) {
        const items = [];
        items[0] = arg0;
        arr = items;
      }
      const Commands = closure_2_2.Commands;
      const result = Commands.updateToolbarMenuElements(tmp.current, arr.map(() => { /* body not rendered: F11172 */ }));
    } else {
      const _console = console;
      console.warn("[RNScreens] Reference to native header config component has not been updated yet.");
    }
  }
}
