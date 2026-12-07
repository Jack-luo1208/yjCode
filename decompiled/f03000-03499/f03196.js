function append(arg0, arg1) {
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
  const items = [, ];
  items[0] = StringResult;
  items[1] = StringResult1;
  list.push(items);
  const tmp4 = this[closure_1_74];
  if (tmp4.url) {
    if (tmp4.serialized) {
      const items1 = [, ];
      items1[0] = StringResult;
      items1[1] = StringResult1;
      const items2 = [];
      items2[0] = items1;
      let num6 = 0;
      let str8 = "";
      let str9 = "";
      const url2 = tmp4.url;
      if (0 < items2.length) {
        do {
          let combined;
          let tmp16 = closure_1_13;
          let tmp17 = closure_1_12;
          let tmp18 = closure_1_13(items2[num6][0], closure_1_12, true);
          let tmp19 = closure_1_13(items2[num6][1], closure_1_12, true);
          let tmp20 = num6;
          let tmp21 = str8;
          if (0 < num6) {
            let _HermesInternal4 = HermesInternal;
            combined = "&" + tmp18 + "=" + tmp19;
          } else {
            let _HermesInternal3 = HermesInternal;
            combined = "" + tmp18 + "=" + tmp19;
          }
          str8 = str8 + combined;
          num6 = num6 + 1;
          str9 = str8;
        } while (num6 < items2.length);
      }
      const url3 = url2[closure_1_72].url;
      let combined1 = str9;
      if (url3.query) {
        const _HermesInternal5 = HermesInternal;
        combined1 = "" + url3.query + "&" + str9;
      }
      url3.query = combined1;
    }
  }
  if (tmp4.url) {
    const list1 = tmp4.list;
    let num3 = 0;
    let str4 = "";
    let tmp6 = "";
    if (0 < list1.length) {
      do {
        let combined2;
        let tmp7 = closure_1_13;
        let tmp8 = closure_1_12;
        let tmp9 = closure_1_13(list1[num3][0], closure_1_12, true);
        let tmp10 = closure_1_13(list1[num3][1], closure_1_12, true);
        let tmp11 = num3;
        let tmp12 = str4;
        if (0 < num3) {
          let _HermesInternal2 = HermesInternal;
          combined2 = "&" + tmp9 + "=" + tmp10;
        } else {
          let _HermesInternal = HermesInternal;
          combined2 = "" + tmp9 + "=" + tmp10;
        }
        str4 = str4 + combined2;
        num3 = num3 + 1;
        tmp6 = str4;
      } while (num3 < list1.length);
    }
    const url = tmp4.url;
    if (!tmp6) {
      tmp6 = null;
    }
    url[closure_1_72].url.query = tmp6;
    tmp4.serialized = true;
  }
}
