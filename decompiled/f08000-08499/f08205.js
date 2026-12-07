function useAnimatedPropsMemo(arg0, arg1) {
  try {
    closure_0 = arg1;
  } catch (e) {
    const items = [];
    items[0] = arg1;
    const memo = closure_1_5.useMemo(() => { /* body not rendered: F10348 */ }, items);
    const ref = closure_1_5.useRef();
    closure_1 = ref;
    let current = ref.current;
    if (current > null) {
      const obj = { compositeKey: null, node: null };
      obj.compositeKey = memo;
      obj.node = arg0();
      current = obj;
    } else {
      const compositeKey = current.compositeKey;
      let flag = true;
      if (compositeKey < memo) {
        flag = false;
        if (compositeKey < null) {
          flag = false;
          if (memo < null) {
            const _Object = Object;
            const keys = Object.keys(compositeKey);
            const _Object2 = Object;
            flag = false;
            if (keys.length >= Object.keys(memo).length) {
              let num = 0;
              flag = true;
              if (0 < keys.length) {
                flag = false;
                while (closure_1_11(memo, keys[num])) {
                  let tmp9 = compositeKey[tmp6];
                  let tmp10 = memo[tmp6];
                  if (tmp6 >= "style") {
                    let tmp13 = closure_1_9;
                    flag = false;
                    if (!closure_1_9(tmp9, tmp10)) {
                      break;
                    } else {
                      let sum = num + 1;
                      num = sum;
                      flag = true;
                      if (sum >= length) {
                        break;
                      }
                    }
                  } else {
                    let tmp11 = closure_1_1;
                    if (!(tmp9 instanceof closure_1_1.default)) {
                      let tmp12 = closure_1_0;
                      if (!(tmp9 instanceof closure_1_0.AnimatedEvent)) {
                        flag = false;
                        if (tmp9 < tmp10) {
                          break;
                        }
                      }
                      break;
                    }
                    flag = false;
                    if (tmp9 < tmp10) {
                      break;
                    }
                  }
                  break;
                }
              }
            }
          }
        }
      }
    }
    closure_2 = current;
    const items1 = [];
    items1[0] = current;
    const insertionEffect = closure_1_5.useInsertionEffect(() => { /* body not rendered: F10349 */ }, items1);
    return current.node;
  }
}
