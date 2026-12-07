function URL(arg0, arg1) {
  const merged = Object.assign({ _searchParamsInstance: null });
  const tmp2 = arg1;
  if (tmp2) {
    const obj = /^(?:(?:(?:https?|ftp):)?\/\/)(?:(?:[1-9]\d?|1\d\d|2[01]\d|22[0-3])(?:\.(?:1?\d{1,2}|2[0-4]\d|25[0-5])){2}(?:\.(?:[1-9]\d?|1\d\d|2[0-4]\d|25[0-4]))|(?:(?:[a-z0-9\u00a1-\uffff][a-z0-9\u00a1-\uffff_-]{0,62})?[a-z0-9\u00a1-\uffff]\.)*(?:[a-z\u00a1-\uffff]{2,}\.?))(?::\d{2,5})?(?:[/?#]\S*)?$/;
    if (!obj.test(arg0)) {
      let str1;
      if (typeof arg1 === "string") {
        str1 = arg1;
        const obj2 = /^(?:(?:(?:https?|ftp):)?\/\/)(?:(?:[1-9]\d?|1\d\d|2[01]\d|22[0-3])(?:\.(?:1?\d{1,2}|2[0-4]\d|25[0-5])){2}(?:\.(?:[1-9]\d?|1\d\d|2[0-4]\d|25[0-4]))|(?:(?:[a-z0-9\u00a1-\uffff][a-z0-9\u00a1-\uffff_-]{0,62})?[a-z0-9\u00a1-\uffff]\.)*(?:[a-z\u00a1-\uffff]{2,}\.?))(?::\d{2,5})?(?:[/?#]\S*)?$/;
        if (!obj2.test(arg1)) {
          const _TypeError = TypeError;
          const _HermesInternal = HermesInternal;
          const self = this;
          const self2 = this;
          const typeError = new TypeError("Invalid base URL: " + arg1);
          throw typeError;
        }
      } else {
        str1 = arg1.toString();
      }
      let substr = str1;
      if (str1.endsWith("/")) {
        substr = str1.slice(0, str1.length - 1);
      }
      let combined = arg0;
      if (!arg0.startsWith("/")) {
        const _HermesInternal2 = HermesInternal;
        combined = "/" + arg0;
      }
      let str3 = combined;
      if (substr.endsWith(combined)) {
        str3 = "";
      }
      const _HermesInternal3 = HermesInternal;
      merged._url = "" + substr + str3;
    }
    return merged;
  }
  merged._url = arg0;
  const _url = merged._url;
  if (_url.includes("#")) {
    const str5 = merged._url;
    const parts = str5.split("#");
    const str6 = parts[0];
    const obj5 = str6.split("://")[1];
    if (!obj5.includes("/")) {
      merged._url = parts.join("/#");
    }
  }
  const _url2 = merged._url;
  if (!_url2.endsWith("/")) {
    const _url3 = merged._url;
    if (!_url3.includes("?")) {
      const _url4 = merged._url;
      if (!_url4.includes("#")) {
        const str11 = merged._url;
        const obj6 = str11.split("://")[1];
        if (obj6) {
          if (!obj6.includes("/")) {
            merged._url = `${tmp._url}/`;
          }
        }
      }
    }
  }
}
