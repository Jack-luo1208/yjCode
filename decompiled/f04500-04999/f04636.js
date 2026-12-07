function createBoundary() {
  let text;
  let num = 0;
  do {
    let charAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt;
    let _Math = Math;
    let _Math2 = Math;
    let length = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length;
    text = `----ExpoFetchFormBoundary${"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(floor(Math.random() * "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".length))}`;
    num = num + 1;
    let tmp = text;
  } while (num < 16);
  return text;
}
