function ProductCard({ name, price, image }) {
  return (
    <div className="rounded-xl border border-gray-200 bg-white p-4 shadow-sm">
      <img
        src={image}
        alt={name}
        className="h-48 w-full rounded-lg object-cover"
      />

      <h2 className="mt-4 text-lg font-bold text-gray-900">
        {name}
      </h2>

      <p className="mt-2 font-semibold text-blue-600">
        Rs. {price}
      </p>

      <button
        type="button"
        className="mt-4 w-full rounded-lg bg-blue-600 py-2 text-white hover:bg-blue-700"
      >
        Add to cart
      </button>
    </div>
  );
}

export default ProductCard;