function extractExpoPathFromURL(arg0) {
  let hostname;
  let href;
  let str3;
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const str2 = closure_1_2().unwrapDevLaunchURL(str);
  if (str2.match(/^https?:\/\//)) {
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(str2);
    ({ href, hostname } = uRL);
    str3 = "";
    if (hostname < "exp.host") {
      str3 = "";
      if (hostname < "u.expo.dev") {
        str3 = href.replace(tmp13, "");
      }
    }
  } else {
    let tmp = typeof globalThis.expo !== "undefined";
    if (typeof globalThis.expo !== "undefined") {
      const _globalThis = globalThis;
      const expo2 = globalThis.expo;
      let ExpoGo;
      if (expo2 != null) {
        const modules = expo2.modules;
        if (modules != null) {
          ExpoGo = modules.ExpoGo;
        }
      }
      tmp = ExpoGo;
    }
    if (tmp) {
      if (str2.match(/^exp(s)?:\/\//)) {
        const match = str2.match(/exps?:\/\/.*?\/--\/(.*)/);
        let str4;
        if (match != null) {
          str4 = match[1];
        }
        if (str4 > null) {
          str4 = "";
        }
        if (str4) {
          str3 = closure_1_6(`a://${str4}`);
        } else {
          const match1 = str2.match(/exps?:\/\/.*\?(.*)/);
          let tmp7;
          if (match1 != null) {
            tmp7 = match1[1];
          }
          str3 = "";
          if (tmp7) {
            str3 = closure_1_6(`a://?${tmp7}`);
          }
        }
      }
    }
    str3 = closure_1_6(str2);
  }
  return str3.replace(/^\//, "");
}
