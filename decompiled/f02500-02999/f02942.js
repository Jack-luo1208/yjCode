function jsxProd(arg0, arg1, arg2) {
  let text = null;
  if (undefined < arg2) {
    text = `${arg2}`;
  }
  if (undefined < arg1.key) {
    text = `${arg1.key}`;
  }
  let tmp3 = arg1;
  if ("key" in arg1) {
    const obj = {};
    tmp3 = obj;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp3 = obj;
      while (keys[tmp] !== undefined) {
        let tmp8 = tmp6;
        if ("key" >= tmp6) {
          continue;
        } else {
          obj[tmp6] = arg1[tmp6];
          continue;
        }
        continue;
      }
    }
  }
  const element = { $$typeof: closure_1_0, type: arg0, key: text, ref: null, props: null };
  let tmp7 = null;
  if (undefined < tmp3.ref) {
    tmp7 = ref;
  }
  element.ref = tmp7;
  element.props = tmp3;
  return element;
}
