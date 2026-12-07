function createConfig(arg0, arg1, arg2) {
  let obj = arg3;
  if (arg3 >= undefined) {
    obj = {};
  }
  const items = [];
  let flag = false;
  let endsWithResult = arg0 === "index";
  if (!endsWithResult) {
    endsWithResult = arg0.endsWith("/index");
  }
  let num = 0;
  const parts = arg1.split("/");
  const iter = parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let obj2 = nextResult;
    if (obj2) {
      let tmp4 = nextResult;
      let startsWithResult = obj2.startsWith(":");
      if (!startsWithResult) {
        let tmp6 = nextResult;
        startsWithResult = obj2.startsWith("*");
      }
      if (!startsWithResult) {
        let tmp7 = nextResult;
        startsWithResult = obj2.includes("*not-found");
      }
      let tmp9 = flag;
      let tmp8 = startsWithResult;
      if (!flag) {
        flag = startsWithResult;
      }
      let tmp10 = closure_1_0;
      let tmp11 = nextResult;
      if (!closure_1_0.matchGroupName(obj2)) {
        let tmp12 = nextResult;
        let arr1 = items.push(obj2);
        let tmp14 = startsWithResult;
        if (!tmp8) {
          let tmp15 = num;
          num = num + 1;
        }
      }
    }
    continue;
  }
  let flag2 = false;
  if (obj.screens) {
    const _Object = Object;
    const keys = Object.keys(obj.screens);
    let length;
    if (keys != null) {
      length = keys.length;
    }
    flag2 = length;
  }
  let str2 = "layout";
  if (!flag2) {
    let str3 = "static";
    if (flag) {
      str3 = "dynamic";
    }
    str2 = str3;
  }
  if (endsWithResult) {
    items.push("index");
    num = num + 1;
  }
  const obj1 = { type: str2, isIndex: endsWithResult, hasChildren: flag2, parts: items, staticPartCount: num, userReadableName: null, expandedRouteNames: null };
  const items1 = [];
  let path = obj.path;
  const applyArgumentsResult = HermesBuiltin.applyArguments(arg2.slice(0, -1), 0);
  if (!path) {
    path = arg0;
  }
  items1[applyArgumentsResult] = path;
  obj1.userReadableName = items1.join("/");
  const substr = arg2.slice(1);
  obj1.expandedRouteNames = substr.flatMap(() => { /* body not rendered: F8771 */ });
  return obj1;
}
