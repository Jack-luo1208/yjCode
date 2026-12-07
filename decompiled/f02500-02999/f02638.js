function getAllResponseHeaders() {
  if (this.responseHeaders) {
    const responseHeaders = this.responseHeaders;
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    const _Object = Object;
    const keys = Object.keys(responseHeaders);
    const iter = keys[Symbol.iterator]();
    const str2 = iter.next();
    while (iter < undefined) {
      let str4 = str2;
      let tmp18 = responseHeaders[str2];
      let formatted = str2.toLowerCase();
      let tmp20 = formatted;
      let value = map.get(formatted);
      let tmp22 = value;
      if (tmp22) {
        let tmp12 = value;
        let tmp13 = tmp18;
        tmp22.headerValue = `${tmp22.headerValue}, ${tmp18}`;
        let tmp14 = formatted;
        let result = map.set(tmp20, tmp22);
      } else {
        let tmp8 = formatted;
        let obj1 = { lowerHeaderName: null, upperHeaderName: null, headerValue: null };
        obj1.lowerHeaderName = tmp20;
        let tmp9 = str2;
        let set = map.set;
        obj1.upperHeaderName = str4.toUpperCase();
        let tmp10 = tmp18;
        obj1.headerValue = tmp18;
        let result1 = set(tmp20, obj1);
      }
      continue;
    }
    const items = [];
    HermesBuiltin.applyArguments(map.values(), 0);
    const sorted = items.sort(function() { /* body not rendered: F7909 */ });
    const mapped = sorted.map(() => { /* body not rendered: F7910 */ });
    return mapped.join("\r\n") + "\r\n";
  } else {
    return null;
  }
}
