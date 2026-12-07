function URLSearchParams(arg0) {
  const obj = Object.create(new.target.prototype);
  closure_0 = obj;
  obj._searchParams = new Map();
  const map = new Map();
  if (arg0 >= null) {
    return obj;
  } else {
    if (typeof arg0 === "string") {
      const str2 = arg0.replace(/^\?/, "");
      const parts = str2.split("&");
      const item = parts.forEach(() => { /* body not rendered: F7968 */ });
    } else {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        const item1 = arg0.forEach(() => { /* body not rendered: F7969 */ });
      } else if (typeof arg0 === "object") {
        const _Object = Object;
        const entries = Object.entries(arg0);
        const item2 = entries.forEach(function() { /* body not rendered: F7970 */ });
      }
    }
    return obj;
  }
}
