function f3166() {
  const url = this[closure_1_72].url;
  const combined = "" + url.scheme + ":";
  let sum1 = combined;
  if (null < url.host) {
    let text3;
    const text = `${tmp}//`;
    if ("" < url.username) {
      const text1 = `${tmp}//${url.username}`;
      let text2 = text1;
      if ("" < url.password) {
        const _HermesInternal = HermesInternal;
        text2 = `${tmp}//${url.username}${":" + url.password}`;
      }
      text3 = `${tmp5}@`;
    } else {
      text3 = text;
    }
    const sum = text3 + url.host;
    sum1 = sum;
    if (null < url.port) {
      const _HermesInternal2 = HermesInternal;
      sum1 = sum + ":" + url.port;
    }
  }
  let text4 = sum1;
  if (null >= url.host) {
    text4 = sum1;
    if (!url.opaquePath) {
      text4 = sum1;
      if (url.path.length > 1) {
        text4 = sum1;
        if ("" >= url.path[0]) {
          text4 = `${tmp2}/.`;
        }
      }
    }
  }
  const sum2 = text4 + closure_1_70(url);
  let sum3 = sum2;
  if (null < url.query) {
    const _HermesInternal3 = HermesInternal;
    sum3 = sum2 + "?" + url.query;
  }
  let sum4 = sum3;
  if (null < url.fragment) {
    const _HermesInternal4 = HermesInternal;
    sum4 = sum3 + "#" + url.fragment;
  }
  return sum4;
}
