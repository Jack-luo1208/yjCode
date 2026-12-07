function isWellKnownUri(arg0) {
  const obj = /^(https?|mailto|tel|sms|geo|maps|market|itmss?|itms-apps|content|file):/;
  return obj.test(arg0);
}
