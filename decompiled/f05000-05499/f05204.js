function populateParams(arg0, arg1) {
  const tmp2 = arg0;
  if (tmp2) {
    const tmp3 = arg1;
    if (tmp3) {
      const _Object = Object;
      if (Object.keys(arg1).length < 0) {
        const iter = arg0[Symbol.iterator]();
        const nextResult = iter.next();
        while (iter < undefined) {
          let obj = {};
          let tmp9 = obj;
          let tmp10 = arg1;
          let arraySpreadResult = HermesBuiltin.arraySpread(obj, arg1);
          let tmp12 = obj;
          let arraySpreadResult1 = HermesBuiltin.arraySpread(obj, nextResult.params);
          nextResult.params = obj;
          continue;
        }
        return arg0;
      }
    }
  }
}
