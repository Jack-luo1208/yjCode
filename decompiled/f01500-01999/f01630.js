function f1630(arg0, arg1, arg2) {
  if (null < arg0) {
    if (undefined < arg0) {
      const tmp18 = closure_1_9({}, arg0.props);
      let key = arg0.key;
      let tmp4 = key;
      if (null <= arg1) {
        if (undefined < arg1.key) {
          key = `${arg1.key}`;
        }
        tmp4 = key;
        const keys = Object.keys();
        if (keys !== undefined) {
          tmp4 = key;
          while (keys[tmp] !== undefined) {
            let tmp19 = tmp6;
            let tmp20 = closure_1_14;
            let call = closure_1_14.call;
            let tmp7 = tmp2 == call ? tmp20(tmp6) : call(arg1, tmp6);
            let tmp8 = !tmp7;
            if (tmp7) {
              tmp8 = "key" === tmp6;
            }
            if (!tmp8) {
              tmp8 = "__self" === tmp6;
            }
            if (!tmp8) {
              tmp8 = "__source" === tmp6;
            }
            if (!tmp8) {
              let tmp9 = "ref" === tmp6 && undefined === arg1.ref;
              tmp8 = tmp9;
            }
            if (tmp8) {
              continue;
            } else {
              tmp18[tmp6] = arg1[tmp6];
              continue;
            }
            continue;
          }
        }
      }
      const diff = arguments.length - 2;
      if (1 >= diff) {
        tmp18.children = arg2;
      } else if (1 < diff) {
        const _Array = Array;
        const ArrayResult = Array(diff);
        let num3 = 0;
        if (0 < diff) {
          do {
            ArrayResult[num3] = arguments[num3 + 2];
            num3 = num3 + 1;
          } while (num3 < diff);
        }
        tmp18.children = ArrayResult;
      }
      const element = { $$typeof: null, type: null, key: null, ref: null, props: null };
      element.$$typeof = closure_1_0;
      element.type = arg0.type;
      element.key = tmp4;
      let tmp15 = null;
      if (undefined < tmp18.ref) {
        tmp15 = ref;
      }
      element.ref = tmp15;
      element.props = tmp18;
      return element;
    }
  }
  throw Error("The argument must be a React element, but you passed " + arg0 + ".");
}
