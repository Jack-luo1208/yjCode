function f7923(arg0) {
  let obj;
  try {
    obj = {};
  } catch (e) {
    HermesBuiltin.arraySpread(obj, arg0);
    const headers = arg0.headers;
    const items = [];
    for (const key10009 in headers) {
      let tmp7 = key10009;
      let items1 = [, ];
      items1[0] = key10009;
      items1[1] = headers[key10009];
      let arr1 = items.push(items1);
      continue;
    }
    obj.headers = items;
    return obj;
  }
}
