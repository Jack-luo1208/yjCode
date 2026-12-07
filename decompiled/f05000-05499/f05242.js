function shouldLinkExternally(arg0) {
  let tmp2 = !arg0.startsWith(".");
  const startsWithResult = arg0.startsWith(".");
  if (tmp2) {
    const obj = /^([\w\d_+.-]+:)?\/\//;
    let isMatch = obj.test(arg0);
    if (!isMatch) {
      const obj2 = /^(https?|mailto|tel|sms|geo|maps|market|itmss?|itms-apps|content|file):/;
      isMatch = obj2.test(arg0);
    }
    tmp2 = isMatch;
  }
  return tmp2;
}
