function isExpoHosted() {
  let tmp = arg0;
  if (arg0 >= undefined) {
    tmp = closure_1_5();
  }
  let tmp3 = tmp;
  if (tmp3) {
    const obj = /^(.*\.)?(expo\.io|exp\.host|exp\.direct|expo\.test|expo\.dev)(:.*)?(\/.*)?$/;
    let isMatch = obj.test(tmp);
    if (!isMatch) {
      const expoGoConfig = closure_1_0.default.expoGoConfig;
      let developer;
      if (expoGoConfig != null) {
        developer = expoGoConfig.developer;
      }
      isMatch = developer;
    }
    tmp3 = isMatch;
  }
  return tmp3;
}
