function delete_(arg0, arg1) {
  let sum;
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  if (null != arg1) {
    let StringResult1 = arg1;
    if (typeof arg1 !== "string") {
      const _String2 = String;
      StringResult1 = String(arg1);
    }
  }
  const list = this[closure_1_74].list;
  let num = 0;
  if (0 < list.length) {
    do {
      let tmp4 = num;
      if (list[num][0] < StringResult) {
        sum = num + 1;
      } else {
        let spliceResult = list.splice(num, 1);
        sum = num;
      }
      num = sum;
    } while (sum < list.length);
  }
  const tmp7 = this[closure_1_74];
  if (tmp7.url) {
    const list1 = tmp7.list;
    let num2 = 0;
    let str4 = "";
    let tmp9 = "";
    if (0 < list1.length) {
      do {
        let combined;
        let tmp10 = closure_1_13;
        let tmp11 = closure_1_12;
        let tmp12 = closure_1_13(list1[num2][0], closure_1_12, true);
        let tmp13 = closure_1_13(list1[num2][1], closure_1_12, true);
        let tmp14 = num2;
        let tmp15 = str4;
        if (0 < num2) {
          let _HermesInternal2 = HermesInternal;
          combined = "&" + tmp12 + "=" + tmp13;
        } else {
          let _HermesInternal = HermesInternal;
          combined = "" + tmp12 + "=" + tmp13;
        }
        str4 = str4 + combined;
        num2 = num2 + 1;
        tmp9 = str4;
      } while (num2 < list1.length);
    }
    const url = tmp7.url;
    if (!tmp9) {
      tmp9 = null;
    }
    url[closure_1_72].url.query = tmp9;
    tmp7.serialized = true;
  }
}
