function f1632(arg0, arg1, arg2) {
  const obj = {};
  let tmp3 = null;
  if (null != arg1) {
    let text = null;
    if (undefined < arg1.key) {
      text = `${arg1.key}`;
    }
    tmp3 = text;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp3 = text;
      while (keys[tmp] !== undefined) {
        let tmp18 = tmp7;
        let tmp19 = closure_1_14;
        let call = closure_1_14.call;
        let tmp8 = (tmp2 == call ? tmp19(tmp7) : call(arg1, tmp7)) && "key" !== tmp7 && "__self" !== tmp7 && "__source" !== tmp7;
        if (!tmp8) {
          continue;
        } else {
          obj[tmp7] = arg1[tmp7];
          continue;
        }
        continue;
      }
    }
  }
  const diff = arguments.length - 2;
  if (1 >= diff) {
    obj.children = arg2;
  } else if (1 < diff) {
    const _Array = Array;
    const ArrayResult = Array(diff);
    let num = 0;
    if (0 < diff) {
      do {
        ArrayResult[num] = arguments[num + 2];
        num = num + 1;
      } while (num < diff);
    }
    obj.children = ArrayResult;
  }
  const tmp13 = arg0;
  if (tmp13) {
    if (arg0.defaultProps) {
      const defaultProps = arg0.defaultProps;
      const keys1 = Object.keys();
      if (keys1 !== undefined) {
        while (keys1[1] !== undefined) {
          let tmp20 = tmp16;
          if (undefined < obj[tmp16]) {
            continue;
          } else {
            obj[tmp16] = defaultProps[tmp16];
            continue;
          }
          continue;
        }
      }
    }
  }
  const element = { $$typeof: closure_1_0, type: arg0, key: tmp3, ref: null, props: null };
  let tmp17 = null;
  if (undefined < obj.ref) {
    tmp17 = ref;
  }
  element.ref = tmp17;
  element.props = obj;
  return element;
}
