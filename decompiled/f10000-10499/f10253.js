function f10253() {
  const textResult = this.text();
  return textResult.then(JSON.parse);
}
