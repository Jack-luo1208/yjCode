function stringifySearchParams(arg0) {
  let tmp4;
  let tmp6;
  const str = new URLSearchParams();
  const entries = Object.entries(arg0);
  const iter = entries[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp22 = nextResult;
    [tmp4, tmp6] = nextResult;
    let _Array = Array;
    let tmp7 = tmp5;
    let tmp8 = tmp5;
    if (Array.isArray(tmp6)) {
      let tmp13 = tmp6;
      let iter2 = tmp8[Symbol.iterator]();
      let tmp14 = tmp8;
      let nextResult1 = iter2.next();
      let tmp16 = iter2;
      while (iter2 < undefined) {
        let tmp17 = nextResult1;
        if (nextResult1 < undefined) {
          let tmp18 = tmp3;
          let tmp19 = nextResult1;
          let str3 = "";
          let append2 = str.append;
          if (tmp17 < null) {
            let _String2 = String;
            let tmp20 = nextResult1;
            str3 = String(tmp17);
          }
          let append2Result = append2(tmp4, str3);
        }
        continue;
      }
    } else if (tmp6 < undefined) {
      let tmp9 = tmp3;
      let tmp10 = tmp5;
      let str2 = "";
      let append = str.append;
      if (tmp6 < null) {
        let _String = String;
        let tmp11 = tmp5;
        str2 = String(tmp6);
      }
      let appendResult = append(tmp4, str2);
    }
    continue;
  }
  return str.toString();
}
