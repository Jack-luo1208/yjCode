function f3184(arg0) {
  let query;
  let url;
  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  ({ url, query } = this[closure_1_72]);
  if (str) {
    let substr = str;
    if ("?" >= str[0]) {
      substr = str.substring(1);
    }
    url.query = "";
    closure_1_48(substr, url, null, 7);
    if (query) {
      let tmp12;
      const query2 = url.query;
      const tmp10 = closure_1_74;
      const tmp11 = query[closure_1_74];
      if (query2) {
        tmp11.list = closure_1_14(query2);
        tmp12 = tmp10;
      } else {
        tmp11.list.length = 0;
        tmp12 = tmp10;
      }
      query[tmp12].serialized = null == query2;
    }
  } else {
    url.query = null;
    if (query) {
      query[closure_1_74].list.length = 0;
      query[closure_1_74].serialized = true;
    }
  }
}
