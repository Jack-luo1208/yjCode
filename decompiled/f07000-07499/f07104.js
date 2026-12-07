function mapForRoute(arg0, arg1) {
  let text;
  closure_0 = arg0;
  closure_1 = arg1;
  const obj = { contextKey: arg0.contextKey, filename: null, href: null, isInternal: null, isGenerated: null, children: null };
  if (typeof closure_8 !== "function") {
    const merged = Object.assign();
  }
  const str = arg0.contextKey;
  const parts = str.split("/");
  const str2 = arg0.contextKey;
  if (str2.match(/_layout\.[jt]sx?$/)) {
    text = `${arr[arr.length - 2]}/${arr[arr.length - 1]}`;
  } else {
    const str3 = arg0.route;
    const substr = parts.slice(-str3.split("/").length);
    text = substr.join("/");
  }
  obj.filename = text;
  if (typeof closure_7 !== "function") {
    const merged1 = Object.assign();
  }
  if (typeof closure_6 !== "function") {
    const merged2 = Object.assign();
  }
  const items = [];
  const str4 = arg0.route;
  const applyArgumentsResult = HermesBuiltin.applyArguments(arg1, 0);
  HermesBuiltin.applyArguments(str4.split("/"), applyArgumentsResult);
  const mapped = items.map(() => { /* body not rendered: F9732 */ });
  const found = mapped.filter(Boolean);
  obj.href = `/${obj3.join("/")}`;
  let flag = arg0.internal;
  if (flag > null) {
    flag = false;
  }
  obj.isInternal = flag;
  let flag2 = arg0.generated;
  if (flag2 > null) {
    flag2 = false;
  }
  obj.isGenerated = flag2;
  const items1 = [];
  HermesBuiltin.applyArguments(arg0.children, 0);
  const sorted = items1.sort(closure_3.sortRoutes);
  obj.children = sorted.map(() => { /* body not rendered: F9733 */ });
  return obj;
}
