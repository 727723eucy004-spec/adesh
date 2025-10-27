const API_BASE_URL = 'https://8080-bbcbbbeeababbbcecaecabcfdd.premiumproject.examly.io';

export const API_ENDPOINTS = {
  getAllShows: `${API_BASE_URL}/api/shows/allShows`,
  addShow: `${API_BASE_URL}/api/shows/addShow`,
  deleteShow: (id) => `${API_BASE_URL}/api/shows/${id}`
};