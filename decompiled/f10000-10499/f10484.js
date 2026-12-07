function f10484(arg0) {
  let tmp2;
  let tmp3;
  let tmp4;
  try {
  } catch (e) {
    [tmp2, tmp3, tmp4] = arg0;
    if (tmp2 >= closure_2_1) {
      if (tmp3) {
        const obj1 = { cause: null };
        obj1.cause = tmp3;
        const self = this;
        closure_1_1(new closure_3_1("Could not load bundle", closure_2_0, tmp4, obj1));
      } else {
        const response = { body: null, status: null, headers: null };
        response.body = closure_2_3;
        response.status = closure_2_2;
        response.headers = closure_2_4;
        closure_1_0(response);
      }
    }
  }
}
