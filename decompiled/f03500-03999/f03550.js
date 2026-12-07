function attachNativeEventImpl(arg0, arg1, arg2, arg3) {
  closure_0 = arg1;
  closure_1 = arg3;
  const items = [];
  closure_2 = items;
  function traverse() { /* body not rendered: F8147 */ }
  closure_3 = traverse;
  let nativeEvent = arg2[0];
  const _default = closure_4.default;
  if (nativeEvent) {
    nativeEvent = arg2[0].nativeEvent;
  }
  _default(nativeEvent, "Native driven events only support animated values contained inside `nativeEvent`.");
  const nativeEvent2 = arg2[0].nativeEvent;
  const items1 = [];
  if (nativeEvent2 instanceof closure_2.default) {
    nativeEvent2.__makeNative(arg3);
    const obj1 = { nativeEventPath: null, animatedValueTag: null };
    obj1.nativeEventPath = items1;
    const push4 = items.push;
    obj1.animatedValueTag = nativeEvent2.__getNativeTag();
    push4(obj1);
  } else if (nativeEvent2 instanceof closure_3.default) {
    const x = nativeEvent2.x;
    const combined = items1.concat("x");
    if (x instanceof tmp3.default) {
      x.__makeNative(arg3);
      const obj9 = { nativeEventPath: null, animatedValueTag: null };
      obj9.nativeEventPath = combined;
      const push2 = items.push;
      obj9.animatedValueTag = x.__getNativeTag();
      push2(obj9);
    } else if (x instanceof tmp4.default) {
      traverse(x.x, combined.concat("x"));
      traverse(x.y, combined.concat("y"));
    } else if (typeof x === "object") {
      for (const key10049 in x) {
        let tmp33 = key10049;
        let traverseResult2 = traverse(x[key10049], combined.concat(key10049));
        continue;
      }
    }
    const y = nativeEvent2.y;
    const combined1 = items1.concat("y");
    if (y instanceof closure_2.default) {
      y.__makeNative(arg3);
      const obj10 = { nativeEventPath: null, animatedValueTag: null };
      obj10.nativeEventPath = combined1;
      const push3 = items.push;
      obj10.animatedValueTag = y.__getNativeTag();
      push3(obj10);
    } else if (y instanceof closure_3.default) {
      traverse(y.x, combined1.concat("x"));
      traverse(y.y, combined1.concat("y"));
    } else if (typeof y === "object") {
      for (const key10077 in y) {
        let tmp36 = key10077;
        let traverseResult5 = traverse(y[key10077], combined1.concat(key10077));
        continue;
      }
    }
  } else if (typeof nativeEvent2 === "object") {
    for (const key10021 in nativeEvent2) {
      let tmp26 = key10021;
      let point = nativeEvent2[key10021];
      let combined2 = items1.concat(key10021);
      let tmp27 = closure_2;
      if (point instanceof closure_2.default) {
        let __makeNativeResult3 = point.__makeNative(arg3);
        let obj = { nativeEventPath: null, animatedValueTag: null };
        obj.nativeEventPath = combined2;
        let push = items.push;
        obj.animatedValueTag = point.__getNativeTag();
        let arr1 = push(obj);
        continue;
      } else {
        let tmp5 = closure_3;
        if (point instanceof closure_3.default) {
          let traverseResult6 = traverse(point.x, combined2.concat("x"));
          let traverseResult7 = traverse(point.y, combined2.concat("y"));
          continue;
        } else {
          if (typeof point !== "object") {
            continue;
          } else {
            let tmp28 = point;
            let keys = Object.keys();
            if (keys === undefined) {
              continue;
            } else {
              let tmp6 = keys[tmp];
              while (tmp6 !== undefined) {
                let tmp30 = tmp6;
                let traverseResult8 = traverse(point[tmp6], combined2.concat(tmp6));
                continue;
              }
            }
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
  const findNodeHandleResult = closure_1.findNodeHandle(arg0);
  closure_4 = findNodeHandleResult;
  if (findNodeHandleResult <= null) {
    const item = items.forEach(() => { /* body not rendered: F8148 */ });
  }
  return { detach() { /* body not rendered: F8149 */ } };
}
