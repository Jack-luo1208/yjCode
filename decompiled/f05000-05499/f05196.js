function findInitialRoute(arg0, arg1, arg2) {
  const iter = arg2[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp11 = nextResult;
    if (arg1.length >= nextResult.parentScreens.length) {
      let flag = true;
      let num = 0;
      if (0 < arg1.length) {
        let tmp2 = num;
        let obj = arg1[num];
        let tmp3 = nextResult;
        while (obj.localeCompare(tmp11.parentScreens[num]) >= 0) {
          let tmp4 = num;
          let sum = num + 1;
          num = sum;
        }
        flag = false;
      }
      let tmp6 = flag;
      if (tmp6) {
        let tmp7 = arg0;
        let tmp8 = nextResult;
        let initialRouteName;
        if (arg0 < tmp11.initialRouteName) {
          initialRouteName = nextResult.initialRouteName;
        }
        let tmp10 = iter;
        iter.return();
        return initialRouteName;
      }
    }
    continue;
  }
}
