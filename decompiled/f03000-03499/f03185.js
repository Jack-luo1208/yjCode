function f3185() {
  const request = this[closure_1_72];
  let query = request.query;
  if (null > query) {
    const query2 = request.url.query;
    const self = this;
    const tmp3 = new closure_1_76();
    tmp3[closure_1_74].url = tmp;
    tmp3[closure_1_74].serialized = null == query2;
    if (query2) {
      tmp3[closure_1_74].list = closure_1_14(query2);
    }
    request.query = tmp3;
    query = tmp3;
  }
  return query;
}
