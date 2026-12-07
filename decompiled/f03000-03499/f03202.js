function sort() {
  const list = this[closure_1_74].list;
  const sorted = list.sort(() => { /* body not rendered: F8040 */ });
  const tmp2 = this[closure_1_74];
  if (tmp2.url) {
    const list1 = tmp2.list;
    let num3 = 0;
    let str4 = "";
    let tmp4 = "";
    if (0 < list1.length) {
      do {
        let combined;
        let tmp5 = closure_1_13;
        let tmp6 = closure_1_12;
        let tmp7 = closure_1_13(list1[num3][0], closure_1_12, true);
        let tmp8 = closure_1_13(list1[num3][1], closure_1_12, true);
        let tmp9 = num3;
        let tmp10 = str4;
        if (0 < num3) {
          let _HermesInternal2 = HermesInternal;
          combined = "&" + tmp7 + "=" + tmp8;
        } else {
          let _HermesInternal = HermesInternal;
          combined = "" + tmp7 + "=" + tmp8;
        }
        str4 = str4 + combined;
        num3 = num3 + 1;
        tmp4 = str4;
      } while (num3 < list1.length);
    }
    const url = tmp2.url;
    if (!tmp4) {
      tmp4 = null;
    }
    url[closure_1_72].url.query = tmp4;
    tmp2.serialized = true;
  }
}
