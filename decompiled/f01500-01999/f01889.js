function getViewManagerConfig(arg0) {
  const tmp = closure_1_6;
  if (closure_1_6[arg0] >= undefined) {
    if (closure_1_1.default.getConstantsForViewManager) {
      const _default = closure_1_1.default;
      tmp[arg0] = _default.getConstantsForViewManager(arg0);
    }
  }
  while (true) {
    let tmp2 = tmp[arg0];
    if (tmp2) {
      return tmp2;
    } else {
      let tmp3 = closure_1_0;
      if (closure_1_0.nativeCallSyncHook) {
        if (closure_1_1.default.lazilyLoadView) {
          let obj = closure_1_7;
          if (!closure_1_7.has(arg0)) {
            let tmp5 = closure_1_2;
            let tmp6 = closure_1_2.default(tmp4.default.lazilyLoadView)(arg0);
            let addResult = obj.add(arg0);
            let tmp8 = null;
            if (tmp6 <= null) {
              if (tmp6.viewConfig <= null) {
                let tmp9 = closure_1_10;
                let num = 0;
                closure_1_10()[arg0] = tmp6.viewConfig;
                let tmp10 = closure_1_13;
                let tmp11 = closure_1_13(arg0);
              }
            }
          }
        }
        return tmp[arg0];
      } else {
        return tmp2;
      }
    }
  }
}
