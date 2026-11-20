import ProductCard from "./componenets/componenetshomepage";
import headphones from "./productimages/c-d-x-PDX_a_82obo-unsplash.jpg";

function Home() {
  return (
    <main className="min-h-screen bg-gray-100 p-6">
      <h1 className="mb-6 text-3xl font-bold">
        Featured Products
      </h1>

      <div className="grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-3">
        <ProductCard
          name="Headphones"
          price={5000}
          image={headphones}
        />
      </div>
    </main>
  );
}

export default Home;