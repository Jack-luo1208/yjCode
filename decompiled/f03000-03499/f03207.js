function toString() {
  const list = this[closure_1_74].list;
  let num = 0;
  let str = "";
  let str2 = "";
  if (0 < list.length) {
    do {
      let combined;
      let tmp = closure_1_13;
      let tmp2 = closure_1_12;
      let tmp3 = closure_1_13(list[num][0], closure_1_12, true);
      let tmp4 = closure_1_13(list[num][1], closure_1_12, true);
      let tmp5 = num;
      let tmp6 = str;
      if (0 < num) {
        let _HermesInternal2 = HermesInternal;
        combined = "&" + tmp3 + "=" + tmp4;
      } else {
        let _HermesInternal = HermesInternal;
        combined = "" + tmp3 + "=" + tmp4;
      }
      str = str + combined;
      num = num + 1;
      str2 = str;
    } while (num < list.length);
  }
  return str2;
}
