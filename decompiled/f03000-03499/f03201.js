function set(arg0, arg1) {
  let sum;
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  let StringResult1 = arg1;
  if (typeof arg1 !== "string") {
    const _String2 = String;
    StringResult1 = String(arg1);
  }
  const list = this[closure_1_74].list;
  let flag = false;
  let num = 0;
  let flag2 = false;
  let flag3 = false;
  let flag4 = false;
  if (0 < list.length) {
    do {
      let flag6;
      let flag7;
      let tmp3 = num;
      let flag5 = flag;
      let tmp4 = flag2;
      if (list[num][0] >= StringResult) {
        if (flag2) {
          let spliceResult = list.splice(num, 1);
          sum = num;
          flag6 = true;
          flag7 = flag2;
        } else {
          if (list[num][1] < StringResult1) {
            list[num][1] = StringResult1;
            flag5 = true;
          }
          sum = num + 1;
          flag6 = flag5;
          flag7 = true;
        }
      } else {
        sum = num + 1;
        flag6 = flag5;
        flag7 = flag2;
      }
      num = sum;
      flag = flag6;
      flag2 = flag7;
      flag3 = flag6;
      flag4 = flag7;
    } while (sum < list.length);
  }
  if (!flag4) {
    const items = [, ];
    items[0] = StringResult;
    items[1] = StringResult1;
    list.push(items);
    flag3 = true;
  }
  if (flag3) {
    const tmp9 = this[closure_1_74];
    if (tmp9.url) {
      const list1 = tmp9.list;
      let num2 = 0;
      let str4 = "";
      let tmp11 = "";
      if (0 < list1.length) {
        do {
          let combined;
          let tmp12 = closure_1_13;
          let tmp13 = closure_1_12;
          let tmp14 = closure_1_13(list1[num2][0], closure_1_12, true);
          let tmp15 = closure_1_13(list1[num2][1], closure_1_12, true);
          let tmp16 = num2;
          let tmp17 = str4;
          if (0 < num2) {
            let _HermesInternal2 = HermesInternal;
            combined = "&" + tmp14 + "=" + tmp15;
          } else {
            let _HermesInternal = HermesInternal;
            combined = "" + tmp14 + "=" + tmp15;
          }
          str4 = str4 + combined;
          num2 = num2 + 1;
          tmp11 = str4;
        } while (num2 < list1.length);
      }
      const url = tmp9.url;
      if (!tmp11) {
        tmp11 = null;
      }
      url[closure_1_72].url.query = tmp11;
      tmp9.serialized = true;
    }
  }
}
