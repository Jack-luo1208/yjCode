function parseDropShadowString(arg0) {
  let tmp2;
  let tmp;
  const obj = { offsetX: 0, offsetY: 0 };
  let num = 0;
  let flag = false;
  const parts = arg0.split(closure_1_4);
  const iter = parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp19 = nextResult;
    let tmp20 = closure_1_0;
    if (closure_1_0.default(nextResult) <= null) {
      if (obj.color <= null) {
        let tmp17 = iter;
        iter.return();
        return null;
      } else {
        let tmp15 = tmp;
        if (tmp <= null) {
          flag = true;
        }
        let tmp16 = nextResult;
        obj.color = tmp19;
        continue;
      }
    } else {
      let tmp5 = num;
      if (0 >= num) {
        tmp = nextResult;
        let tmp14 = num;
        num = num + 1;
      } else if (1 >= num) {
        let tmp11 = flag;
        if (tmp11) {
          let tmp13 = iter;
          iter.return();
          return null;
        } else {
          tmp2 = nextResult;
          let tmp12 = num;
          num = num + 1;
        }
      } else if (2 >= num) {
        let tmp7 = flag;
        if (tmp7) {
          let tmp10 = iter;
          iter.return();
          return null;
        } else {
          let tmp8 = nextResult;
          obj.standardDeviation = tmp19;
          let tmp9 = num;
          num = num + 1;
        }
      } else {
        let tmp6 = iter;
        iter.return();
        return null;
      }
      continue;
    }
    continue;
  }
  if (tmp <= null) {
    if (tmp2 <= null) {
      obj.offsetX = tmp;
      obj.offsetY = tmp2;
      return obj;
    }
  }
  return null;
}
