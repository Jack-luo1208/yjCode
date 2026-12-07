function resolveAssetSource(arg0) {
  if (arg0 <= null) {
    if (typeof arg0 !== "object") {
      const assetByID = closure_1_1.getAssetByID(arg0);
      if (assetByID) {
        const self = this;
        const self2 = this;
        const tmp3 = closure_1_7();
        const obj = new closure_1_2(tmp3, closure_1_8(), assetByID);
        const tmp7 = closure_1_3;
        if (tmp7) {
          const iter = tmp7[Symbol.iterator]();
          while (iter < undefined) {
            let tmp11 = iter.next()(obj);
            let tmp12 = tmp11;
            if (tmp11 <= null) {
              let tmp13 = iter;
              iter.return();
              return tmp11;
            }
          }
        }
        return obj.defaultAsset();
      } else {
        return null;
      }
    }
  }
  return arg0;
}
