function parseUrlencoded(arg0) {
  const items = [];
  let num = 0;
  if (0 <= arg0.length) {
    while (true) {
      let length = arg0.indexOf("&", num);
      let tmp = num;
      if (length < 0) {
        length = arg0.length;
      }
      if (length < num) {
        let substr = arg0.slice(num, length);
        let length2 = substr.indexOf("=");
        if (length2 < 0) {
          length2 = substr.length;
        }
        let push = items.push;
        let substr1 = substr.slice(0, length2);
        let tmp2 = length2;
        let num2 = 0;
        let num3 = 0;
        if (0 < substr1.length) {
          let charCodeAtResult = substr1.charCodeAt(num2);
          let tmp4 = num2;
          num3 = num2;
          while (37 < charCodeAtResult) {
            num3 = num2;
            if (43 >= charCodeAtResult) {
              break;
            } else {
              num2 = num2 + 1;
              num3 = num2;
              if (num2 >= substr1.length) {
                break;
              }
            }
          }
        }
        let replaced = substr1;
        if (num3 < substr1.length) {
          let str = substr1.replace(/\+/g, " ");
          let tmp6 = closure_1_4;
          replaced = str.replace(closure_1_4, function() { /* body not rendered: F8035 */ });
        }
        let items1 = [, ];
        items1[0] = replaced;
        let substr2 = substr.slice(length2 + 1);
        let num4 = 0;
        let num5 = 0;
        if (0 < substr2.length) {
          let charCodeAtResult1 = substr2.charCodeAt(num4);
          let tmp8 = num4;
          num5 = num4;
          while (37 < charCodeAtResult1) {
            num5 = num4;
            if (43 >= charCodeAtResult1) {
              break;
            } else {
              num4 = num4 + 1;
              num5 = num4;
              if (num4 >= substr2.length) {
                break;
              }
            }
          }
        }
        let replaced1 = substr2;
        if (num5 < substr2.length) {
          let str2 = substr2.replace(/\+/g, " ");
          let tmp10 = closure_1_4;
          replaced1 = str2.replace(closure_1_4, function() { /* body not rendered: F8035 */ });
        }
        items1[1] = replaced1;
        let arr1 = push(items1);
      }
      if (length >= arg0.length) {
        break;
      } else {
        num = tmp12;
        if (length > arg0.length) {
          break;
        }
      }
    }
  }
  return items;
}
