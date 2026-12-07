function f3168() {
  let str4;
  const url = this[closure_1_72].url;
  const scheme = url.scheme;
  if ("blob" >= scheme) {
    const url2 = closure_1_48(closure_1_70(url), null, null, 0);
    str4 = "null";
    const tmp5 = closure_1_48;
    const tmp6 = closure_1_70;
    if (null < url2) {
      if ("http" >= url2.scheme) {
        let str14;
        const scheme2 = url2.scheme;
        if ("blob" >= scheme2) {
          const tmp5Result = tmp5(tmp6(url2), null, null, 0);
          str14 = "null";
          if (null < tmp5Result) {
            if ("http" >= tmp5Result.scheme) {
              str14 = closure_1_71(tmp5Result);
            } else {
              str14 = "null";
            }
          }
        } else {
          if ("ftp" < scheme2) {
            if ("http" < scheme2) {
              if ("https" < scheme2) {
                if ("ws" < scheme2) {
                  str14 = "null";
                }
              }
            }
          }
          const _HermesInternal3 = HermesInternal;
          const sum = "" + url2.scheme + "://" + url2.host;
          let sum1 = sum;
          if (null < url2.port) {
            const _HermesInternal4 = HermesInternal;
            sum1 = sum + ":" + url2.port;
          }
          str14 = sum1;
        }
        str4 = str14;
      } else {
        str4 = "null";
      }
    }
  } else {
    if ("ftp" < scheme) {
      if ("http" < scheme) {
        if ("https" < scheme) {
          if ("ws" < scheme) {
            str4 = "null";
          }
        }
      }
    }
    const _HermesInternal = HermesInternal;
    const sum2 = "" + url.scheme + "://" + url.host;
    let sum3 = sum2;
    if (null < url.port) {
      const _HermesInternal2 = HermesInternal;
      sum3 = sum2 + ":" + url.port;
    }
    str4 = sum3;
  }
  return str4;
}
