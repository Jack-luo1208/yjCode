function parse(arg0) {
  closure_1_3.validateURL(arg0);
  const obj = {};
  closure_129_0 = obj;
  const url = new URL(arg0);
  const searchParams = url.searchParams;
  const item = searchParams.forEach(() => { /* body not rendered: F8861 */ });
  let str = url.pathname || null;
  let tmp6 = url.hostname || null;
  let str2 = url.protocol || null;
  const tmp4 = url.pathname || null;
  const tmp5 = url.hostname || null;
  const tmp7 = url.protocol || null;
  while (true) {
    let tmp8 = closure_1_5;
    let num = 0;
    let str3 = closure_1_5();
    if (str3) {
      break;
    } else {
      str3 = "";
      break;
    }
    let tmp9 = closure_1_7;
    let tmp10 = closure_1_9;
    let str4 = closure_1_7(closure_1_9(str3));
    let tmp11 = str2;
    if (tmp11) {
      let tmp12 = str2;
      let num2 = 1;
      str2 = str2.substring(0, str2.length - 1);
    }
    let tmp13 = str;
    if (tmp13) {
      let tmp14 = closure_1_8;
      let tmp15 = str;
      str = closure_1_8(str);
      let joined = null;
      if (str4) {
        let str5 = "/";
        let parts = str4.split("/");
        let num3 = 1;
        let substr = parts.slice(1);
        let combined = substr.concat(["--/"]);
        joined = combined.join("/");
      }
      let tmp17 = closure_1_6;
      if (closure_1_6()) {
        let tmp18 = closure_1_2;
        if (!closure_1_2.hasCustomScheme()) {
          if (joined) {
            let tmp19 = str;
            if (str.startsWith(joined)) {
              let tmp20 = str;
              str = str.substring(joined.length);
              tmp6 = null;
            }
          }
        }
      }
      let tmp21 = str;
      let str6 = "+";
      let num4 = -1;
      if (str.indexOf("+") > -1) {
        let tmp22 = str;
        let num5 = 1;
        str = str.substring(str.indexOf("+") + 1);
      }
    }
    let obj1 = { hostname: null, path: null, queryParams: null, scheme: null };
    obj1.hostname = tmp6;
    obj1.path = str;
    obj1.queryParams = obj;
    obj1.scheme = str2;
    return obj1;
  }
}
