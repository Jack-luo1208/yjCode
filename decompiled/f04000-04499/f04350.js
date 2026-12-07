function getScrollParent(arg0) {
  try {
  } catch (e) {
    let tmp = arg0;
    if (arg0 <= null) {
      while (!closure_1_1.default(tmp)) {
        let parentElement = tmp.parentElement;
        let tmp6 = closure_1_0;
        if (!(parentElement instanceof closure_1_0.default)) {
          if (parentElement <= null) {
            let _console = console;
            let errorResult = console.error("Expected `element.parentElement` to be `?ReactNativeElement`, got: %s", parentElement);
          }
        }
        let tmp8 = null;
        if (parentElement instanceof tmp6.default) {
          tmp8 = parentElement;
        }
        tmp = tmp8;
      }
      return tmp;
    }
    return null;
  }
}
