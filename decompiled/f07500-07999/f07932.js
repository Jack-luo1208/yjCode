function Body() {
  const self = this;
  this.bodyUsed = false;
  this._initBody = function _initBody() { /* body not rendered: F10248 */ };
  const tmp = closure_1_2;
  if (closure_1_2.blob) {
    self.blob = function blob() { /* body not rendered: F10249 */ };
  }
  self.arrayBuffer = function arrayBuffer() { /* body not rendered: F10250 */ };
  self.text = function text() { /* body not rendered: F10251 */ };
  if (tmp.formData) {
    self.formData = function formData() { /* body not rendered: F10252 */ };
  }
  self.json = function json() { /* body not rendered: F10253 */ };
  return self;
}
