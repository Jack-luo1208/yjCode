function next(arg0) {
  let target;
  let targetRect;
  let thresholdRect;
  ({ target, targetRect, thresholdRect } = arg0);
  closure_129_0 = undefined;
  if (target instanceof closure_1_0.default) {
    let FALLBACK_ESTIMATED_HEIGHT;
    const _Math = Math;
    const _Math2 = Math;
    const bound = Math.min(targetRect.y + targetRect.height, thresholdRect.y + thresholdRect.height);
    let previousElementSibling = target.previousElementSibling;
    let num2 = 0;
    let obj = target;
    const diff = bound - Math.max(targetRect.y, thresholdRect.y);
    if (previousElementSibling != null) {
      const nodeName = previousElementSibling.nodeName;
      let num5 = 0;
      num2 = 0;
      obj = target;
      if (nodeName.startsWith("RN:VirtualView")) {
        const sum = num5 + 1;
        const previousElementSibling2 = previousElementSibling.previousElementSibling;
        num2 = sum;
        obj = previousElementSibling;
        while (sum < 3) {
          num2 = sum;
          obj = previousElementSibling;
          if (previousElementSibling2 > null) {
            break;
          } else {
            let nodeName2 = previousElementSibling2.nodeName;
            previousElementSibling = previousElementSibling2;
            num5 = sum;
            num2 = sum;
            obj = tmp7;
            if (!nodeName2.startsWith("RN:VirtualView")) {
              break;
            }
          }
        }
      }
    }
    if (0 < num2) {
      FALLBACK_ESTIMATED_HEIGHT = (target.getBoundingClientRect().top - obj.getBoundingClientRect().top) / num2;
    } else {
      FALLBACK_ESTIMATED_HEIGHT = closure_1_1.FALLBACK_ESTIMATED_HEIGHT;
    }
    closure_129_0 = FALLBACK_ESTIMATED_HEIGHT;
    const obj1 = { itemCount: null, spacerStyle: null };
    obj1.itemCount = diff / FALLBACK_ESTIMATED_HEIGHT;
    obj1.spacerStyle = function spacerStyle() { /* body not rendered: F8459 */ };
    return obj1;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Expected target to be a ReactNativeElement. VirtualColumn requires DOM APIs to be enabled in React Native.");
    throw error;
  }
}
