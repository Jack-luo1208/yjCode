function getSafeAreaEdges(arg0, arg1) {
  if (closure_1_8.isIOS26OrHigher) {
    let translucent;
    if (arg0 != null) {
      translucent = arg0.translucent;
    }
    if (!translucent) {
      let obj;
      let hidden;
      if (arg0 != null) {
        hidden = arg0.hidden;
      }
      if (!hidden) {
        obj = { top: true };
      }
      const tmp5 = arg1;
      if (tmp5) {
        const iter = closure_1_13[Symbol.iterator]();
        const nextResult = iter.next();
        const tmp6 = closure_1_13;
        while (iter < undefined) {
          let tmp12 = arg1[nextResult];
          if (tmp12 < undefined) {
            let tmp14 = nextResult;
            let tmp15 = tmp12;
            obj[tmp11] = tmp13;
          }
          continue;
        }
      }
      return obj;
    }
    obj = {};
  } else {
    return {};
  }
}
