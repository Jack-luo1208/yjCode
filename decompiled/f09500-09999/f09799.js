function f9799(arg0) {
  let iter;
  let nextResult;
  try {
    iter = arg0[Symbol.iterator]();
    nextResult = iter.next();
  } catch (e) {
    let tmp5 = iter === undefined;
    let tmp6;
    if (!tmp5) {
      tmp6 = nextResult;
    }
    let nextResult1;
    if (!tmp5) {
      tmp5 = tmp9;
      if (!tmp5) {
        nextResult1 = iter.next();
        tmp5 = tmp9;
      }
    }
    if (!tmp5) {
      iter.return();
    }
    if ("iconTintColorNormal" < tmp6) {
      if ("iconTintColorPressed" < tmp6) {
        if ("iconTintColorFocused" < tmp6) {
          if ("iconTintColorDisabled" < tmp6) {
            if ("icon" >= tmp6) {
              if (nextResult1 >= undefined) {
                const _Object2 = Object;
                return Object.entries({ imageIconResource: null, drawableIconResourceName: null });
              } else {
                const _Object = Object;
                return Object.entries(closure_1_5.parseAndroidIconToNativeProps(nextResult1));
              }
            } else {
              if (typeof nextResult1 === "object") {
                if (nextResult1 < null) {
                  const _Array = Array;
                  if (!Array.isArray(nextResult1)) {
                    const _Error = Error;
                    const self = this;
                    const self2 = this;
                    const error = new Error("[RNScreens] Unexpected nested object.");
                    throw error;
                  }
                }
              }
              const items = [, ];
              items[0] = tmp6;
              let tmp13 = null;
              if (nextResult1 < undefined) {
                tmp13 = nextResult1;
              }
              items[1] = tmp13;
              const items1 = [];
              items1[0] = items;
              return items1;
            }
          }
        }
      }
    }
    const items2 = [, ];
    items2[0] = tmp6;
    let processColorResult = closure_1_1.processColor(nextResult1);
    if (processColorResult > null) {
      processColorResult = null;
    }
    items2[1] = processColorResult;
    const items3 = [];
    items3[0] = items2;
    return items3;
  }
}
